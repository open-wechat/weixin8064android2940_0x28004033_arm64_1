package com.tencent.qqmusic.mediaplayer.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes11.dex */
public class CpuInfoUtil {
    private static final String CUR_CPU_FREQ = "/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq";
    private static final String TAG = "CpuInfoUtil";
    private static OutputCpuThread mCurrThread;

    public static class OutputCpuThread extends Thread {
        public boolean isStop;

        public OutputCpuThread(String str) {
            super(str);
            this.isStop = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws Throwable {
            Process processExec;
            super.run();
            StringBuilder sb6 = new StringBuilder();
            BufferedReader bufferedReader = null;
            try {
                try {
                    processExec = Runtime.getRuntime().exec("top -m 10 -s cpu -t");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
                        bufferedReader = null;
                        loop0: while (true) {
                            int i16 = 0;
                            while (true) {
                                try {
                                    try {
                                        String line = bufferedReader2.readLine();
                                        if (line == null || this.isStop) {
                                            try {
                                                bufferedReader2.close();
                                                break loop0;
                                            } catch (IOException e16) {
                                                Logger.e(CpuInfoUtil.TAG, e16);
                                            }
                                        } else {
                                            i16++;
                                            sb6.append(line);
                                            sb6.append("\n");
                                            if (i16 > 15) {
                                                try {
                                                    Logger.d(CpuInfoUtil.TAG, sb6.toString());
                                                    sb6.delete(0, sb6.length() - 1);
                                                    Thread.sleep(5000L);
                                                    break;
                                                } catch (Exception e17) {
                                                    Logger.e(CpuInfoUtil.TAG, e17);
                                                }
                                            }
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        bufferedReader = bufferedReader2;
                                        Logger.e(CpuInfoUtil.TAG, e);
                                        if (bufferedReader != null) {
                                            try {
                                                bufferedReader.close();
                                            } catch (IOException e19) {
                                                Logger.e(CpuInfoUtil.TAG, e19);
                                            }
                                        }
                                        if (processExec != null) {
                                            processExec.destroy();
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    bufferedReader = bufferedReader2;
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException e26) {
                                            Logger.e(CpuInfoUtil.TAG, e26);
                                        }
                                    }
                                    if (processExec == null) {
                                        throw th;
                                    }
                                    processExec.destroy();
                                    throw th;
                                }
                            }
                        }
                    } catch (Exception e27) {
                        e = e27;
                    }
                } catch (Exception e28) {
                    e = e28;
                    processExec = null;
                } catch (Throwable th7) {
                    th = th7;
                    processExec = null;
                }
                processExec.destroy();
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    public static void outputCpuHZToLog() {
    }

    public static void outputThreadInfoToLog() {
    }

    public static synchronized void startProcessInfoOutput() {
    }

    public static synchronized void stopProcessInfoOutput() {
        mCurrThread = null;
    }
}
