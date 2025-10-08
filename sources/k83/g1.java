package k83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class g1 extends com.tencent.mm.ui.contact.item.t {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1 f287390b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var) {
        super(h1Var);
        this.f287390b = h1Var;
    }

    @Override // com.tencent.mm.ui.contact.item.t, com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c3b, viewGroup, false);
        com.tencent.mm.ui.contact.item.s sVar = this.f287390b.I;
        sVar.f194001b = (ImageView) viewInflate.findViewById(R.id.a_4);
        sVar.f194002c = (TextView) viewInflate.findViewById(R.id.odf);
        sVar.f194003d = (TextView) viewInflate.findViewById(R.id.cut);
        sVar.f194000a = viewInflate.findViewById(R.id.mjc);
        sVar.f194004e = (CheckBox) viewInflate.findViewById(R.id.mie);
        viewInflate.setTag(sVar);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.t, com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
        com.tencent.mm.ui.contact.item.s sVar = (com.tencent.mm.ui.contact.item.s) bVar;
        com.tencent.mm.ui.contact.item.u uVar = (com.tencent.mm.ui.contact.item.u) dVar;
        String str = uVar.f193896y;
        if (str == null || str.length() <= 0) {
            sVar.f194001b.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(sVar.f194001b, uVar.f193896y);
        }
        q10.t tVar = (q10.t) bv4.n0.c(q10.t.class);
        CharSequence charSequence = uVar.f193895x;
        TextView textView = sVar.f194002c;
        ((o10.d0) tVar).getClass();
        com.tencent.mm.plugin.fts.ui.e3.a(charSequence, textView);
        if (!this.f287390b.f193914e) {
            sVar.f194004e.setVisibility(8);
            return;
        }
        if (z16) {
            sVar.f194004e.setChecked(true);
            sVar.f194004e.setEnabled(false);
            sVar.f194004e.setBackgroundResource(R.raw.checkbox_selected_grey_dark);
        } else {
            sVar.f194004e.setChecked(z17);
            sVar.f194004e.setEnabled(true);
            if (z17) {
                sVar.f194004e.setBackgroundResource(R.raw.checkbox_selected);
            } else {
                sVar.f194004e.setBackgroundResource(R.drawable.f38064os);
            }
        }
        sVar.f194004e.setVisibility(0);
    }
}
