package com.tencent.mm.ui.widget.dialog;

import android.app.Dialog;
import android.os.Message;

/* loaded from: classes8.dex */
public abstract class d {
    public static void a(Dialog dialog, String str) {
        try {
            Message message = (Message) hn5.b.h(dialog).f(str);
            if (message != null) {
                message.recycle();
            }
        } catch (Exception unused) {
        }
        try {
            hn5.b.h(dialog).k(str, null);
        } catch (Exception unused2) {
        }
    }

    public static void b(Dialog dialog) {
        a(dialog, "mCancelMessage");
        a(dialog, "mDismissMessage");
        a(dialog, "mShowMessage");
        try {
            dialog.setOnCancelListener(null);
        } catch (Exception unused) {
        }
        try {
            dialog.setOnDismissListener(null);
        } catch (Exception unused2) {
        }
        try {
            dialog.setOnShowListener(null);
        } catch (Exception unused3) {
        }
    }
}
