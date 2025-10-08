package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Random;

/* loaded from: classes9.dex */
public class r3 extends fs2.c {

    /* renamed from: n */
    public final /* synthetic */ s3 f129412n;

    public r3(s3 s3Var, k3 k3Var) {
        this.f129412n = s3Var;
    }

    @Override // fs2.c
    public boolean i() {
        s3 s3Var = this.f129412n;
        if (s3Var.f129422f == null) {
            s3Var.f129422f = w6.N("/sdcard/test_insert_msg_words.txt").split(",");
        }
        if (s3Var.f129423g == null) {
            s3Var.f129423g = new ArrayList();
            Cursor cursorR = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().r();
            while (cursorR.moveToNext()) {
                s3Var.f129423g.add(cursorR.getString(0));
            }
            cursorR.close();
        }
        if (s3Var.f129422f != null) {
            int[] iArr = {1000, 2000, 5000, 10000, 20000, 50000, 100000};
            for (int i16 = 0; i16 < 7; i16++) {
                for (int i17 = 0; i17 < iArr[i16]; i17++) {
                    String[] strArr = s3Var.f129422f;
                    Random random = new Random();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (int i18 = 0; i18 < 300; i18++) {
                        stringBuffer.append(strArr[random.nextInt(strArr.length - 1)]);
                    }
                    String string = stringBuffer.toString();
                    i8 i8Var = new i8();
                    i8Var.setType(1);
                    i8Var.p1(1);
                    i8Var.C1(4);
                    i8Var.g1(string);
                    i8Var.G1((String) s3Var.f129423g.get(i16));
                    i8Var.h1(System.currentTimeMillis());
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSearchTestLogic", "InsertMsgInfoTask %d %d %d %d", Integer.valueOf(i17), Integer.valueOf(iArr[i16]), Integer.valueOf(string.length()), Long.valueOf(i8Var.getMsgId()));
                }
            }
        }
        return true;
    }
}
