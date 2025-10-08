package com.tencent.thumbplayer.core.common;

import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioManager;
import android.media.audiofx.AudioEffect;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.RandomAccessFile;
import java.util.regex.Pattern;
import u3.j;

/* loaded from: classes11.dex */
public class TPSystemInfo {
    public static final int CHIP_ARM_AARCH64 = 7;
    public static final int CHIP_ARM_LATER = 50;
    public static final int CHIP_ARM_V5 = 3;
    public static final int CHIP_ARM_V6 = 4;
    public static final int CHIP_ARM_V7_NENO = 6;
    public static final int CHIP_ARM_V7_NO_NENO = 5;
    public static final int CHIP_MIPS = 2;
    public static final int CHIP_UNKNOW = 0;
    public static final int CHIP_X86 = 1;
    public static final int CPU_HW_HISI = 2;
    public static final int CPU_HW_MTK = 1;
    public static final int CPU_HW_OTHER = -1;
    public static final int CPU_HW_QUALCOMM = 0;
    public static final int CPU_HW_SAMSUNG = 3;
    public static final int SDK_INT;
    private static long sAppInstallTime;
    public static int sScreenHeight;
    public static int sScreenWidth;
    private static final String DEVICE_MANUFACTURER = Build.MANUFACTURER;
    private static final String DEVICE_OS_VERSION = Build.VERSION.RELEASE;
    private static final String PRODUCT_DEVICE = Build.DEVICE;
    private static final String PRODUCT_BOARD = Build.BOARD;
    private static String sProcessorName = "N/A";
    private static String sFeature = "";
    private static String sCpuHardware = "";
    private static String sDeviceName = "";
    private static int sCpuArchitecture = 0;
    private static int sCpuHWProducter = -1;
    private static int sCpuHWProductIdx = -1;
    private static int sAudioBestSampleRate = 0;
    private static int sAudioBestFramesPerBust = 0;
    private static final String[][] sCpuPerfList = {new String[]{"MSM7227", "MSM7627", "MSM7227T", "MSM7627T", "MSM7227A", "MSM7627A", "QSD8250", "QSD8650", "MSM7230", "MSM7630", "APQ8055", "MSM8255", "MSM8655", "MSM8255T", "MSM8655T", "MSM8225", "MSM8625", "MSM8260", "MSM8660", "MSM8x25Q", "MSM8x26", "MSM8x10", "MSM8x12", "MSM8x30", "MSM8260A", "MSM8660A", "MSM8960", "MSM8208", "MSM8916", "MSM8960T", "MSM8909", "MSM8916v2", "MSM8936", "MSM8909v2", "MSM8917", "APQ8064", "APQ8064T", "MSM8920", "MSM8939", "MSM8937", "MSM8939v2", "MSM8940", "MSM8952", "MSM8974", "MSM8x74AA", "MSM8x74AB", "MSM8x74AC", "MSM8953", "APQ8084", "MSM8953Pro", "MSM8992", "MSM8956", "MSM8976", "MSM8976Pro", "MSM8994", "MSM8996", "MSM8996Pro", "MSM8998", "SDM845", "SM8150", "SM8250", "SM8250-AB", "SM8250-AC", "SM8350", "SM8350-AC", "SM8450"}, new String[]{"MT6516", "MT6513", "MT6573", "MT6515M", "MT6515", "MT6575", "MT6572", "MT6577", "MT6589", "MT6582", "MT6592", "MT6595", "MT6735", "MT6750", "MT6753", "MT6752", "MT6755", "MT6755", "MT6755T", "MT6795", "MT6757", "MT675x", "MT6797", "MT6797T", "MT6797X", "MT6771V", "MT6799", "MT6769Z", "MT6785T", "MT6853V", "MT6853V", "MT6873", "MT6874", "MT6875", "MT6877", "MT6885", "MT6889V", "MT6889Z", "MT6891Z", "MT6893", "MT6983"}, new String[]{"K3V2", "K3V2E", "K3V2+", "Kirin910", "Kirin920", "Kirin925", "Kirin928", "Kirin620", "Kirin650", "Kirin655", "Kirin930", "Kirin935", "Kirin950", "Kirin955", "Kirin960", "Kirin970", "Kirin810", "Kirin980", "Kirin820", "Kirin985", "Kirin990", "Kirin9000E", "Kirin9000"}, new String[]{"S5L8900", "S5PC100", "Exynos3110", "Exynos3475", "Exynos4210", "Exynos4212", "SMDK4x12", "Exynos4412", "Exynos5250", "Exynos5260", "Exynos5410", "Exynos5420", "Exynos5422", "Exynos5430", "Exynos5800", "Exynos5433", "Exynos7580", "Exynos7870", "Exynos7870", "Exynos7420", "Exynos8890", "Exynos890", "Exynos8895", "Exynos9810", "Exynos9820", "Exynos9825", "Exynos990", "Exynos1080", "Exynos2100", "Exynos2200"}};
    private static long sMaxCpuFreq = -1;
    private static long sCurrentCpuFreq = -1;
    private static int sNumOfCores = -1;
    private static int sCpuArch = -1;
    private static int sOpenGLVersion = 0;

    static {
        int i16 = Build.VERSION.SDK_INT;
        if (i16 == 25) {
            String str = Build.VERSION.CODENAME;
            if (!TextUtils.isEmpty(str) && str.charAt(0) == 'O') {
                i16 = 26;
            }
        }
        SDK_INT = i16;
    }

    private static boolean checkPermission(Context context, String str) {
        if (!hasMarshmallow()) {
            return true;
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if ("android.permission.WRITE_SETTINGS".equals(str)) {
            return Settings.System.canWrite(context);
        }
        try {
            return j.a(context, str) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    public static int getBestAudioFramesPerBust() {
        return sAudioBestFramesPerBust;
    }

    public static int getBestAudioSampleRate() {
        return sAudioBestSampleRate;
    }

    public static int getCpuArchFromId(int i16) {
        if (i16 != 64) {
            switch (i16) {
                case 5:
                    return 3;
                case 6:
                    return 4;
                case 7:
                    return 6;
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    return 0;
            }
        }
        return 7;
    }

    public static int getCpuArchitecture() throws IOException {
        int i16 = sCpuArch;
        if (-1 != i16) {
            return i16;
        }
        StringBuilder sb6 = new StringBuilder("getCpuArchitecture Build.CPU_ABI: ");
        String str = Build.CPU_ABI;
        sb6.append(str);
        TPNativeLog.printLog(2, sb6.toString());
        if (str.contains("arm64-v8a")) {
            sCpuArch = 7;
            return 7;
        }
        if (str != null && (str.contains("x86") || str.contains("X86"))) {
            sCpuArch = 1;
        } else if (str == null || !(str.contains("mips") || str.contains("Mips"))) {
            if (sCpuArchitecture == 0) {
                getCpuInfo();
            }
            TPNativeLog.printLog(2, "getCpuArchitecture mCpuArchitecture:" + sCpuArchitecture);
            if (!TextUtils.isEmpty(sCpuHardware) && sCpuHardware.contains("MSM8994")) {
                sCpuArch = 7;
                return 7;
            }
            if (isARMV5Whitelist()) {
                sCpuArch = 3;
                return 3;
            }
            if (!TextUtils.isEmpty(sProcessorName) && sProcessorName.contains("ARMv6")) {
                sCpuArch = 4;
                return 4;
            }
            if (!TextUtils.isEmpty(sProcessorName) && sProcessorName.contains("AArch64")) {
                sCpuArch = 7;
                return 7;
            }
            if (sCpuArchitecture == 7 && !TextUtils.isEmpty(sFeature) && !sFeature.contains("neon") && !sFeature.contains("asimd")) {
                sCpuArch = 4;
                return 4;
            }
            sCpuArch = getCpuArchFromId(sCpuArchitecture);
        } else {
            sCpuArch = 2;
        }
        return sCpuArch;
    }

    private static int getCpuHWProducer(String str) {
        if (str.isEmpty()) {
            return -1;
        }
        if (str.contains("Exynos") || str.contains("SMDK") || str.contains("S5L8900") || str.contains("S5PC100")) {
            return 3;
        }
        if (str.contains("Kirin") || str.contains("K3V")) {
            return 2;
        }
        if (str.contains("MSM") || str.contains("APQ") || str.contains("QSD") || str.contains("SDM") || str.contains("SM")) {
            return 0;
        }
        return str.contains("MT6") ? 1 : -1;
    }

    public static int getCpuHWProductIndex(String str) {
        if (sCpuHWProducter < 0) {
            sCpuHWProducter = getCpuHWProducer(str);
        }
        int i16 = sCpuHWProducter;
        if (i16 >= 0 && sCpuHWProductIdx < 0) {
            String[] strArr = sCpuPerfList[i16];
            int i17 = -1;
            for (int i18 = 0; i18 < strArr.length; i18++) {
                if (str.contains(strArr[i18]) && (-1 == i17 || strArr[i18].length() > strArr[i17].length())) {
                    i17 = i18;
                }
            }
            sCpuHWProductIdx = i17;
        }
        return sCpuHWProductIdx;
    }

    public static int getCpuHWProducter(String str) {
        if (sCpuHWProducter < 0) {
            sCpuHWProducter = getCpuHWProducer(str);
        }
        return sCpuHWProducter;
    }

    public static String getCpuHarewareName() throws IOException {
        if (TextUtils.isEmpty(sCpuHardware)) {
            getCpuInfo();
        }
        return sCpuHardware;
    }

    public static void getCpuInfo() throws IOException {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader = null;
        try {
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(new FileInputStream("/proc/cpuinfo"), rv.f32703b);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader2);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                inputStreamReader2.close();
                                bufferedReader.close();
                                return;
                            }
                            parseCpuInfoLine(line);
                        } catch (Throwable unused) {
                            inputStreamReader = inputStreamReader2;
                            try {
                                sCpuHardware = "Unknown";
                                sCpuArchitecture = 0;
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th6) {
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (IOException e16) {
                                        TPNativeLog.printLog(4, e16.getMessage());
                                        throw th6;
                                    }
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                throw th6;
                            }
                        }
                    }
                } catch (Throwable unused2) {
                    bufferedReader = null;
                }
            } catch (Throwable unused3) {
                bufferedReader = null;
            }
        } catch (IOException e17) {
            TPNativeLog.printLog(4, e17.getMessage());
        }
    }

    public static long getCurrentCpuFreq() {
        InputStreamReader inputStreamReader;
        Throwable th6;
        BufferedReader bufferedReader;
        Exception e16;
        IOException e17;
        FileNotFoundException e18;
        String line;
        long j16 = sCurrentCpuFreq;
        if (j16 > 0) {
            return j16;
        }
        try {
            try {
                try {
                    inputStreamReader = new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq"), rv.f32703b);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } catch (FileNotFoundException e19) {
                        bufferedReader = null;
                        e18 = e19;
                    } catch (IOException e26) {
                        bufferedReader = null;
                        e17 = e26;
                    } catch (Exception e27) {
                        bufferedReader = null;
                        e16 = e27;
                    } catch (Throwable th7) {
                        bufferedReader = null;
                        th6 = th7;
                    }
                } catch (FileNotFoundException e28) {
                    inputStreamReader = null;
                    e18 = e28;
                    bufferedReader = null;
                } catch (IOException e29) {
                    inputStreamReader = null;
                    e17 = e29;
                    bufferedReader = null;
                } catch (Exception e36) {
                    inputStreamReader = null;
                    e16 = e36;
                    bufferedReader = null;
                } catch (Throwable th8) {
                    inputStreamReader = null;
                    th6 = th8;
                    bufferedReader = null;
                }
                try {
                    line = bufferedReader.readLine();
                } catch (FileNotFoundException e37) {
                    e18 = e37;
                    TPNativeLog.printLog(4, e18.getMessage());
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return j;
                } catch (IOException e38) {
                    e17 = e38;
                    TPNativeLog.printLog(4, e17.getMessage());
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return j;
                } catch (Exception e39) {
                    e16 = e39;
                    TPNativeLog.printLog(4, e16.getMessage());
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return j;
                } catch (Throwable th9) {
                    th6 = th9;
                    TPNativeLog.printLog(4, th6.getMessage());
                    return j;
                }
                if (line == null) {
                    inputStreamReader.close();
                    bufferedReader.close();
                    inputStreamReader.close();
                    bufferedReader.close();
                    return 0L;
                }
                String strTrim = line.trim();
                j = strTrim.length() > 0 ? Long.parseLong(strTrim) : 1024000L;
                sCurrentCpuFreq = j;
                inputStreamReader.close();
                bufferedReader.close();
                return j;
            } finally {
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            }
        } catch (Throwable th10) {
            TPNativeLog.printLog(4, th10.getMessage());
            return 0L;
        }
    }

    public static String getDeviceManufacturer() {
        return DEVICE_MANUFACTURER;
    }

    public static synchronized String getDeviceName() {
        if (TextUtils.isEmpty(sDeviceName)) {
            sDeviceName = Build.MODEL;
        }
        return sDeviceName;
    }

    public static long getMaxCpuFreq() throws IOException {
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        String line;
        long j16 = sMaxCpuFreq;
        if (-1 != j16) {
            return j16;
        }
        InputStreamReader inputStreamReader2 = null;
        try {
            try {
                inputStreamReader = new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"), rv.f32703b);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        line = bufferedReader.readLine();
                    } catch (IOException unused) {
                        inputStreamReader2 = inputStreamReader;
                        if (inputStreamReader2 != null) {
                            inputStreamReader2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        sMaxCpuFreq = j;
                        TPNativeLog.printLog(2, "MaxCpuFreq " + sMaxCpuFreq);
                        return j;
                    } catch (Throwable unused2) {
                        inputStreamReader2 = inputStreamReader;
                        if (inputStreamReader2 != null) {
                            inputStreamReader2.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        sMaxCpuFreq = j;
                        TPNativeLog.printLog(2, "MaxCpuFreq " + sMaxCpuFreq);
                        return j;
                    }
                } catch (IOException unused3) {
                    bufferedReader = null;
                } catch (Throwable unused4) {
                    bufferedReader = null;
                }
            } catch (IOException unused5) {
                bufferedReader = null;
            } catch (Throwable unused6) {
                bufferedReader = null;
            }
        } catch (IOException e16) {
            TPNativeLog.printLog(4, e16.getMessage());
        }
        if (line == null) {
            inputStreamReader.close();
            bufferedReader.close();
            try {
                inputStreamReader.close();
                bufferedReader.close();
            } catch (IOException e17) {
                TPNativeLog.printLog(4, e17.getMessage());
            }
            return 0L;
        }
        String strTrim = line.trim();
        j = strTrim.length() > 0 ? Long.parseLong(strTrim) : 0L;
        inputStreamReader.close();
        bufferedReader.close();
        sMaxCpuFreq = j;
        TPNativeLog.printLog(2, "MaxCpuFreq " + sMaxCpuFreq);
        return j;
    }

    public static int getNumCores() {
        int i16 = sNumOfCores;
        if (-1 != i16) {
            return i16;
        }
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.tencent.thumbplayer.core.common.TPSystemInfo.1CpuFilter
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    return Pattern.matches("cpu[0-9]", file.getName());
                }
            });
            if (fileArrListFiles == null) {
                sNumOfCores = 1;
                return 1;
            }
            sNumOfCores = fileArrListFiles.length;
            TPNativeLog.printLog(2, "core num " + sNumOfCores);
            return sNumOfCores;
        } catch (Exception e16) {
            TPNativeLog.printLog(4, e16.getMessage());
            sNumOfCores = 1;
            return 1;
        }
    }

    public static int getOpenGLSupportVersion(Context context) {
        if (sOpenGLVersion == 0) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
                if (activityManager == null) {
                    return sOpenGLVersion;
                }
                sOpenGLVersion = activityManager.getDeviceConfigurationInfo().reqGlEsVersion;
            } catch (Throwable th6) {
                TPNativeLog.printLog(4, th6.getMessage());
            }
        }
        return sOpenGLVersion;
    }

    public static String getOsVersion() {
        return DEVICE_OS_VERSION;
    }

    public static String getProductBoard() {
        return PRODUCT_BOARD;
    }

    public static String getProductDevice() {
        return PRODUCT_DEVICE;
    }

    public static int getScreenHeight(Context context) {
        if (context == null) {
            return 0;
        }
        int i16 = sScreenHeight;
        if (i16 != 0) {
            return i16;
        }
        try {
            sScreenHeight = context.getResources().getDisplayMetrics().heightPixels;
        } catch (Throwable unused) {
            sScreenHeight = 0;
        }
        return sScreenHeight;
    }

    public static int getScreenWidth(Context context) {
        if (context == null) {
            return 0;
        }
        int i16 = sScreenWidth;
        if (i16 != 0) {
            return i16;
        }
        try {
            sScreenWidth = context.getResources().getDisplayMetrics().widthPixels;
        } catch (Throwable unused) {
            sScreenWidth = 0;
        }
        return sScreenWidth;
    }

    public static int getSystemCpuUsage(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return -1;
        }
        float f16 = -1.0f;
        try {
            String[] strArrSplit = str.trim().split("\\s+");
            long systemIdleTime = getSystemIdleTime(strArrSplit);
            long systemUptime = getSystemUptime(strArrSplit);
            String[] strArrSplit2 = str2.trim().split("\\s+");
            long systemIdleTime2 = getSystemIdleTime(strArrSplit2);
            long systemUptime2 = getSystemUptime(strArrSplit2);
            if (systemIdleTime >= 0 && systemUptime >= 0 && systemIdleTime2 >= 0 && systemUptime2 >= 0) {
                if (systemIdleTime2 + systemUptime2 > systemIdleTime + systemUptime && systemUptime2 >= systemUptime) {
                    f16 = ((systemUptime2 - systemUptime) / (r6 - r2)) * 100.0f;
                }
            }
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
        return (int) f16;
    }

    public static long getSystemIdleTime(String[] strArr) {
        try {
            return Long.parseLong(strArr[4]);
        } catch (Throwable unused) {
            return -1L;
        }
    }

    public static long getSystemUptime(String[] strArr) {
        long j16 = 0;
        for (int i16 = 1; i16 < strArr.length; i16++) {
            if (4 != i16) {
                try {
                    j16 += Long.parseLong(strArr[i16]);
                } catch (Throwable unused) {
                    return -1L;
                }
            }
        }
        return j16;
    }

    private static boolean hasMarshmallow() {
        return true;
    }

    public static synchronized void initAudioBestSettings(Context context) {
        if (context != null) {
            if (sAudioBestSampleRate <= 0) {
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
                String property2 = audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
                try {
                    sAudioBestSampleRate = Integer.parseInt(property);
                    sAudioBestFramesPerBust = Integer.parseInt(property2);
                } catch (NumberFormatException e16) {
                    TPNativeLog.printLog(4, e16.getMessage());
                }
            }
        }
    }

    public static boolean isARMV5Whitelist() {
        return getDeviceName().equals("XT882") || getDeviceName().equals("ME860") || getDeviceName().equals("MB860") || getDeviceName().equals("Lenovo P70") || getDeviceName().equals("Lenovo A60") || getDeviceName().equals("Lenovo A366t");
    }

    private static void parseCpuInfoLine(String str) {
        int iIndexOf;
        int iIndexOf2;
        if (str.contains("aarch64") || str.contains("AArch64")) {
            sCpuArchitecture = 64;
        }
        if (str.startsWith("Processor")) {
            int iIndexOf3 = str.indexOf(58);
            if (iIndexOf3 > 1) {
                String strSubstring = str.substring(iIndexOf3 + 1, str.length());
                sProcessorName = strSubstring;
                sProcessorName = strSubstring.trim();
                return;
            }
            return;
        }
        if (str.startsWith("CPU architecture")) {
            if (sCpuArchitecture != 0 || (iIndexOf2 = str.indexOf(58)) <= 1) {
                return;
            }
            String strTrim = str.substring(iIndexOf2 + 1, str.length()).trim();
            if (strTrim.length() > 0 && strTrim.length() < 2) {
                sCpuArchitecture = (int) Long.parseLong(strTrim);
                return;
            } else {
                if (strTrim.length() > 1) {
                    sCpuArchitecture = (int) Long.parseLong(strTrim.substring(0, 1));
                    return;
                }
                return;
            }
        }
        if (str.startsWith("Features")) {
            int iIndexOf4 = str.indexOf(58);
            if (iIndexOf4 > 1) {
                sFeature = str.substring(iIndexOf4 + 1, str.length()).trim();
                return;
            }
            return;
        }
        if (!str.startsWith("Hardware") || (iIndexOf = str.indexOf(58)) <= 1) {
            return;
        }
        sCpuHardware = str.substring(iIndexOf + 1, str.length()).trim().replace(" ", "");
        TPNativeLog.printLog(2, "hardware " + sCpuHardware);
        getCpuHWProductIndex(sCpuHardware);
    }

    private static String readStringFromFile(File file) {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
        } catch (FileNotFoundException e16) {
            e = e16;
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            if (file.length() <= 2147483647L) {
                char[] cArr = new char[(int) file.length()];
                if (bufferedReader.read(cArr, 0, (int) file.length()) > 0) {
                    str = new String(cArr);
                }
            }
        } catch (FileNotFoundException e17) {
            e = e17;
            bufferedReader2 = bufferedReader;
            try {
                throw e;
            } catch (Throwable th6) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th6;
            }
        } catch (Throwable unused3) {
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            return str;
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused4) {
        }
        return str;
    }

    public static String readSystemStat() {
        RandomAccessFile randomAccessFile;
        String line = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile("/proc/stat", "r");
                try {
                    line = randomAccessFile.readLine();
                    randomAccessFile.close();
                } catch (Throwable unused) {
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    return line;
                }
            } catch (Throwable unused2) {
                randomAccessFile = null;
            }
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
        return line;
    }

    public static synchronized void setDeviceName(String str) {
        sDeviceName = str;
    }

    public static boolean supportInDeviceDolbyAudioEffect() {
        boolean z16;
        Exception e16;
        try {
            z16 = false;
            for (AudioEffect.Descriptor descriptor : AudioEffect.queryEffects()) {
                try {
                    if (descriptor.implementor.contains("Dolby Laboratories")) {
                        z16 = true;
                    }
                } catch (Exception e17) {
                    e16 = e17;
                    TPNativeLog.printLog(4, e16.getMessage());
                    return z16;
                }
            }
        } catch (Exception e18) {
            z16 = false;
            e16 = e18;
        }
        return z16;
    }

    private static void writeStringToFile(String str, String str2) throws IOException {
        FileWriter fileWriter = null;
        try {
            File file = new File(str);
            if (file.exists() || !file.createNewFile()) {
                FileWriter fileWriter2 = new FileWriter(file, false);
                try {
                    fileWriter2.write(str2);
                    fileWriter2.flush();
                    fileWriter2.close();
                } catch (Throwable unused) {
                    fileWriter = fileWriter2;
                    if (fileWriter != null) {
                        try {
                            fileWriter.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        } catch (Throwable unused3) {
        }
    }

    public static int getCpuHWProductIndex(int i16, String str) {
        if (i16 >= 0) {
            String[][] strArr = sCpuPerfList;
            if (i16 >= strArr.length || TextUtils.isEmpty(str)) {
                return -1;
            }
            String[] strArr2 = strArr[i16];
            for (int i17 = 0; i17 < strArr2.length; i17++) {
                if (TextUtils.equals(str, strArr2[i17])) {
                    return i17;
                }
            }
        }
        return -1;
    }
}
