package com.tencent.mm.feature.performance;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class l2 implements Runnable {
    public l2(m2 m2Var) {
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        c70.s3 s3VarG = com.tencent.mm.plugin.performance.watchdogs.b0.A.g();
        com.tencent.mm.sdk.platformtools.r4 r4Var = je3.d.f279581a;
        HashSet hashSet = new HashSet();
        int length = -1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/self/maps")));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.endsWith(".so") && line.contains("com.tencent.mm")) {
                        hashSet.add(line.split("/")[r0.length - 1]);
                    }
                } finally {
                }
            }
            bufferedReader.close();
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.performance.Utils", e16, "", new Object[0]);
        }
        Object[] array = hashSet.toArray();
        StringBuilder sb6 = new StringBuilder();
        c70.s3[] s3VarArr = s3VarG.C;
        if (s3VarArr != null && s3VarArr.length > 0) {
            sb6.append("allProcess:");
            for (c70.s3 s3Var : s3VarG.C) {
                sb6.append(s3Var.f19880a);
                sb6.append("-");
                sb6.append(s3Var.f19881b);
                sb6.append("-pss:");
                sb6.append(s3Var.f19904y);
                sb6.append(";");
            }
        }
        if (array != null && (length = array.length) > 0) {
            sb6.append("loaded so:");
            for (Object obj : array) {
                sb6.append(obj);
                sb6.append(";");
            }
        }
        com.tencent.mm.plugin.performance.watchdogs.a0.h(32, s3VarG.f19895p - s3VarG.f19896q, s3VarG.f19893n, s3VarG.f19884e, s3VarG.f19904y, s3VarG.A, sb6.toString(), length, -2L, -2L, -1L, s3VarG.f19903x.totalMem, "", "", "", "", s3VarG.f19905z, s3VarG.f19886g, null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }
}
