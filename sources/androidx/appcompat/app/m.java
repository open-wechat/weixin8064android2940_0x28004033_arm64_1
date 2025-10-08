package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class m extends i0 implements DialogInterface {

    /* renamed from: f */
    public final k f5048f;

    public m(Context context, int i16) {
        super(context, w(context, i16));
        this.f5048f = new k(getContext(), this, getWindow());
    }

    public static int w(Context context, int i16) {
        if (((i16 >>> 24) & 255) >= 1) {
            return i16;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.ae, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0449  */
    @Override // androidx.appcompat.app.i0, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r28) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.m.onCreate(android.os.Bundle):void");
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5048f.f5033w;
        if (nestedScrollView != null && nestedScrollView.c(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f5048f.f5033w;
        if (nestedScrollView != null && nestedScrollView.c(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i16, keyEvent);
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        k kVar = this.f5048f;
        kVar.f5015e = charSequence;
        TextView textView = kVar.A;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
