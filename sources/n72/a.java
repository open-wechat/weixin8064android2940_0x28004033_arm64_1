package n72;

import android.content.Context;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.b3;
import org.json.JSONException;
import pp2.qa;
import wq4.zw2;
import yc2.h0;

/* loaded from: classes3.dex */
public final class a implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p f309203d;

    /* renamed from: e */
    public final /* synthetic */ zw2 f309204e;

    public a(p pVar, zw2 zw2Var) {
        this.f309203d = pVar;
        this.f309204e = zw2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        dialogInterface.dismiss();
        b3 b3Var = b3.f96532a;
        Context contextB3 = this.f309203d.B3();
        String string = this.f309204e.getString(3);
        if (string == null) {
            string = "";
        }
        b3Var.c(contextB3, string);
        ((h0) ((qa) n0.c(qa.class))).ic(10);
    }
}
