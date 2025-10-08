package qo;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;

/* loaded from: classes7.dex */
public class b extends Dialog {

    /* renamed from: d, reason: collision with root package name */
    public Runnable f338306d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f338307e;

    public b(Context context, int i16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super(context, i16);
        this.f338307e = new a(this);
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
            this.f338306d = (Runnable) declaredField.get(this);
            declaredField.set(this, this.f338307e);
        } catch (IllegalAccessException unused2) {
            m2.e("MicroMsg.SafeDismissDialog", "hijack fail IllegalAccessException", null);
        } catch (NoSuchFieldException unused3) {
            m2.e("MicroMsg.SafeDismissDialog", "hijack fail NoSuchFieldException", null);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e16) {
            m2.n("MicroMsg.SafeDismissDialog", e16, "", new Object[0]);
        }
    }
}
