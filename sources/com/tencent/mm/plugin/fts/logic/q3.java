package com.tencent.mm.plugin.fts.logic;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/* loaded from: classes9.dex */
public class q3 extends fs2.c {

    /* renamed from: n */
    public final String f129400n;

    /* renamed from: o */
    public final int f129401o;

    /* renamed from: p */
    public final /* synthetic */ s3 f129402p;

    public q3(s3 s3Var, int i16, String str) {
        this.f129402p = s3Var;
        this.f129401o = i16;
        this.f129400n = str;
    }

    @Override // fs2.c
    public boolean i() {
        s3 s3Var = this.f129402p;
        if (s3Var.f129422f == null) {
            s3Var.f129422f = w6.N("/sdcard/test_insert_msg_words.txt").split(",");
        }
        if (s3Var.f129423g == null) {
            s3Var.f129423g = new ArrayList();
            String str = this.f129400n;
            if (x8.K0(str)) {
                Cursor cursorR = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().r();
                while (cursorR.moveToNext()) {
                    s3Var.f129423g.add(cursorR.getString(0));
                }
                cursorR.close();
            } else {
                s3Var.f129423g.add(str);
            }
        }
        if (s3Var.f129422f != null) {
            int i16 = 0;
            while (true) {
                int i17 = this.f129401o;
                if (i16 >= i17) {
                    break;
                }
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
                List list = s3Var.f129423g;
                i8Var.G1((String) (list.size() > 1 ? list.get(new Random().nextInt(list.size() - 1)) : list.get(0)));
                i8Var.h1(System.currentTimeMillis() - 250327040);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSearchTestLogic", "InsertMsgInfoTask %d %d %d %d", Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(string.length()), Long.valueOf(i8Var.getMsgId()));
                i16++;
            }
        }
        return true;
    }
}
