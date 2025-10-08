package com.tencent.mm.console;

import android.content.Intent;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

/* loaded from: classes6.dex */
public class o3 implements e5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) throws Throwable {
        BufferedWriter bufferedWriter;
        BufferedReader bufferedReader = null;
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "not coolassist or monkey env, disable dump maps cmd.", null);
            return;
        }
        String stringExtra = intent.getStringExtra("process_suffix");
        if (x8.K0(stringExtra)) {
            if (!com.tencent.mm.sdk.platformtools.a3.q()) {
                return;
            }
        } else if (!stringExtra.startsWith(":")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "DUMP_MAPS bad process suffix: %s", stringExtra);
            return;
        } else if (!com.tencent.mm.app.z.f51272c.endsWith(stringExtra)) {
            return;
        }
        String stringExtra2 = intent.getStringExtra("dump_maps_file_name");
        r6 r6Var = new r6(vj0.b.D() + "hprofs");
        if (!r6Var.m()) {
            r6Var.H();
        }
        String str = String.format("%s/%s", r6Var, stringExtra2);
        String str2 = String.format("/proc/%s/maps", Integer.valueOf(Process.myPid()));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "dumpmaps input:%s , out:%s", str2, str);
        try {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(w6.L(str, false)));
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(w6.F(str2)));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            bufferedWriter.write(line, 0, line.length());
                            bufferedWriter.newLine();
                        } catch (Exception e16) {
                            e = e16;
                            bufferedReader = bufferedReader2;
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Shell", e, "ERROR when reading maps", new Object[0]);
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                }
                            }
                            if (bufferedWriter == null) {
                                return;
                            }
                            bufferedWriter.close();
                        } catch (Throwable th6) {
                            th = th6;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused2) {
                                }
                            }
                            if (bufferedWriter == null) {
                                throw th;
                            }
                            try {
                                bufferedWriter.close();
                                throw th;
                            } catch (IOException unused3) {
                                throw th;
                            }
                        }
                    }
                    bufferedWriter.flush();
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused4) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Exception e18) {
            e = e18;
            bufferedWriter = null;
        } catch (Throwable th8) {
            th = th8;
            bufferedWriter = null;
        }
        try {
            bufferedWriter.close();
        } catch (IOException unused5) {
        }
    }
}
