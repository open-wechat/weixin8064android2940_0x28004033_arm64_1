package com.tencent.mm.plugin.qrcode.model;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import tw4.u7;

/* loaded from: classes.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f145742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f145743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f145744f;

    public f(Context context, Intent intent, String str) {
        this.f145742d = context;
        this.f145743e = intent;
        this.f145744f = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        try {
            Context context = this.f145742d;
            if (context != null) {
                Intent intent = this.f145743e;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/qrcode/model/GetA8KeyRedirect$2", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/qrcode/model/GetA8KeyRedirect$2", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.scanner.GetA8KeyRedirect", e16, "", new Object[0]);
            Context context2 = this.f145742d;
            if (context2 != null) {
                u7.g(context2, this.f145744f);
            }
        }
    }
}
