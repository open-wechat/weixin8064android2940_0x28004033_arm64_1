package com.tencent.mm.ui.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.ui.kk;
import java.lang.reflect.Field;

/* loaded from: classes8.dex */
public class h2 extends Dialog {
    private static final String TAG = "MicroMsg.MMDialog";
    private i iOnDialogDismissListener;
    private Runnable mHijackDismissAction;
    private final Runnable mReplaceRunnable;

    public h2(Context context) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context);
        this.mReplaceRunnable = new g2(this);
        b();
    }

    private void b() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        try {
            Field declaredField = Dialog.class.getDeclaredField("mDismissAction");
            declaredField.setAccessible(true);
            try {
                Field declaredField2 = Field.class.getDeclaredField("accessFlags");
                declaredField2.setAccessible(true);
                declaredField2.setInt(declaredField, declaredField.getModifiers() & (-17));
            } catch (Exception unused) {
            }
            this.mHijackDismissAction = (Runnable) declaredField.get(this);
            declaredField.set(this, this.mReplaceRunnable);
        } catch (IllegalAccessException unused2) {
            kk.b(TAG, "hijack fail IllegalAccessException", new Object[0]);
        } catch (NoSuchFieldException unused3) {
            kk.b(TAG, "hijack fail NoSuchFieldException", new Object[0]);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            kk.d(TAG, e16, "", new Object[0]);
        }
        i iVar = this.iOnDialogDismissListener;
        if (iVar != null) {
            iVar.onDialogDismiss(this);
        }
    }

    public void setiOnDialogDismissListener(i iVar) {
        this.iOnDialogDismissListener = iVar;
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e16) {
            kk.d(TAG, e16, "", new Object[0]);
        }
    }

    public h2(Context context, int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, i16);
        this.mReplaceRunnable = new g2(this);
        b();
    }
}
