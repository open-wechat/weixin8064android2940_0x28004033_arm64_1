package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class e6 implements DialogInterface.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f172271d;

    public e6(Context context) {
        this.f172271d = context;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        Context context = this.f172271d;
        String string = context.getString(R.string.l6l);
        Context context2 = this.f172271d;
        tw4.e1.J(context, true, string, "", context2.getString(R.string.l6i), context2.getString(R.string.l6j), new c6(this), new d6(this));
        return true;
    }
}
