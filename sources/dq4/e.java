package dq4;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class e implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMLimitedClearEditText f215574d;

    /* renamed from: e */
    public final /* synthetic */ g f215575e;

    public e(g gVar, MMLimitedClearEditText mMLimitedClearEditText) {
        this.f215575e = gVar;
        this.f215574d = mMLimitedClearEditText;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g gVar = this.f215575e;
        String strTrim = this.f215574d.getText().toString().trim();
        if (strTrim == null || strTrim.length() <= 0) {
            return;
        }
        try {
            d.a(gVar.f215578d, strTrim);
            Context context = gVar.f215578d.f215563d;
            if (context instanceof Activity) {
                l1.fa(((Activity) context).getIntent(), 29, 1, d.f215562o.f215582a);
                k kVar = gVar.f215578d.f215568i;
                if (kVar != null) {
                    com.tencent.mm.plugin.profile.l lVar = ((com.tencent.mm.plugin.profile.y) kVar).f145524b;
                    lVar.h(2L, lVar.f144801d);
                }
            }
        } catch (ArrayIndexOutOfBoundsException e16) {
            m2.n("MicroMsg.FMessageItemView", e16, "", new Object[0]);
            r3 r3Var = gVar.f215578d.f215567h;
            if (r3Var == null || !r3Var.isShowing()) {
                return;
            }
            gVar.f215578d.f215567h.dismiss();
        }
    }
}
