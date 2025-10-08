package ru1;

import android.database.Cursor;
import bv4.n0;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import wq4.gg0;

/* loaded from: classes10.dex */
public abstract class k {
    public static boolean a() {
        ((b0) n0.c(b0.class)).getClass();
        uu4.d dVarB = r4.f().b();
        dVarB.getClass();
        Cursor cursorA = null;
        try {
            try {
                cursorA = dVarB.f376117d.a("select * from EmojiGroupInfo where type=?", new String[]{"1"}, 2);
            } catch (Exception e16) {
                e16.toString();
                if (cursorA != null) {
                }
            }
            if (cursorA == null || !cursorA.moveToFirst()) {
                if (cursorA != null) {
                }
                return z;
            }
            EmojiGroupInfo emojiGroupInfo = new EmojiGroupInfo();
            emojiGroupInfo.convertFrom(cursorA);
            z = !((emojiGroupInfo.field_flag & 256) > 0);
            cursorA.close();
            return z;
        } catch (Throwable th6) {
            if (cursorA != null) {
                cursorA.close();
            }
            throw th6;
        }
    }

    public static boolean b(String str) {
        if (str == null) {
            return false;
        }
        return str.equals("17");
    }

    public static boolean c(gg0 gg0Var) {
        if (gg0Var == null) {
            return false;
        }
        return b(gg0Var.f399871d);
    }
}
