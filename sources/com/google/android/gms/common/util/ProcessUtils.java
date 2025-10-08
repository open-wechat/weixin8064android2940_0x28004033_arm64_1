package com.google.android.gms.common.util;

import android.os.Binder;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes11.dex */
public class ProcessUtils {
    private static String zzaai;
    private static int zzaaj;

    public static class SystemGroupsNotAvailableException extends Exception {
        public SystemGroupsNotAvailableException(String str) {
            super(str);
        }

        public SystemGroupsNotAvailableException(String str, Throwable th6) {
            super(str, th6);
        }
    }

    private ProcessUtils() {
    }

    public static String getCallingProcessName() {
        int callingPid = Binder.getCallingPid();
        return callingPid == zzde() ? getMyProcessName() : zzl(callingPid);
    }

    public static String getMyProcessName() {
        if (zzaai == null) {
            zzaai = zzl(zzde());
        }
        return zzaai;
    }

    public static boolean hasSystemGroups() throws IOException {
        BufferedReader bufferedReaderZzm = null;
        try {
            try {
                int iZzde = zzde();
                StringBuilder sb6 = new StringBuilder(24);
                sb6.append("/proc/");
                sb6.append(iZzde);
                sb6.append("/status");
                bufferedReaderZzm = zzm(sb6.toString());
                return zzk(bufferedReaderZzm);
            } catch (IOException e16) {
                throw new SystemGroupsNotAvailableException("Unable to access /proc/pid/status.", e16);
            }
        } finally {
            IOUtils.closeQuietly(bufferedReaderZzm);
        }
    }

    private static int zzde() {
        if (zzaaj == 0) {
            zzaaj = Process.myPid();
        }
        return zzaaj;
    }

    private static boolean zzk(BufferedReader bufferedReader) throws IOException, NumberFormatException, SystemGroupsNotAvailableException {
        String strTrim;
        long j16;
        do {
            String line = bufferedReader.readLine();
            if (line == null) {
                throw new SystemGroupsNotAvailableException("Missing Groups entry from proc/pid/status.");
            }
            strTrim = line.trim();
        } while (!strTrim.startsWith("Groups:"));
        for (String str : strTrim.substring(7).trim().split("\\s", -1)) {
            try {
                j16 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
            }
            if (j16 >= 1000 && j16 < 2000) {
                return true;
            }
        }
        return false;
    }

    private static String zzl(int i16) throws Throwable {
        Throwable th6;
        BufferedReader bufferedReaderZzm;
        String strTrim = null;
        if (i16 <= 0) {
            return null;
        }
        try {
            StringBuilder sb6 = new StringBuilder(25);
            sb6.append("/proc/");
            sb6.append(i16);
            sb6.append("/cmdline");
            bufferedReaderZzm = zzm(sb6.toString());
            try {
                strTrim = bufferedReaderZzm.readLine().trim();
            } catch (IOException unused) {
            } catch (Throwable th7) {
                th6 = th7;
                IOUtils.closeQuietly(bufferedReaderZzm);
                throw th6;
            }
        } catch (IOException unused2) {
            bufferedReaderZzm = null;
        } catch (Throwable th8) {
            th6 = th8;
            bufferedReaderZzm = null;
        }
        IOUtils.closeQuietly(bufferedReaderZzm);
        return strTrim;
    }

    private static BufferedReader zzm(String str) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return new BufferedReader(new FileReader(str));
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
