package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import org.json.JSONException;
import wq4.l92;
import wq4.ns0;

/* loaded from: classes2.dex */
public final class d7 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f116686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f116687e;

    public d7(lb lbVar, boolean z16) {
        this.f116686d = lbVar;
        this.f116687e = z16;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws JSONException {
        b32.s1 profileContact;
        l92 req = (l92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        lb lbVar = this.f116686d;
        if (integer != 0) {
            tw4.u7.makeText(lbVar.getActivity(), lbVar.getString(R.string.eoi), 0).show();
            return;
        }
        b32.g gVar = b32.h.f11556a;
        b32.s1 s1VarB = gVar.b(lbVar.getUsername());
        if (s1VarB != null) {
            int integer2 = req.getInteger(1);
            boolean z16 = this.f116687e;
            if (integer2 == 1) {
                s1VarB.field_extFlag |= 16384;
                if (z16) {
                    tw4.u7.i(lbVar.getActivity(), lbVar.getString(R.string.eom), R.raw.icons_filled_eyes_off);
                }
                if (b32.g.h(gVar, lbVar.getUsername(), null, true, false, 10, null) && (profileContact = lbVar.getProfileContact()) != null) {
                    lb.B3(lbVar, profileContact);
                }
            } else {
                s1VarB.field_extFlag &= -16385;
                if (z16) {
                    tw4.u7.i(lbVar.getActivity(), lbVar.getString(R.string.eon), R.raw.icons_filled_done);
                }
            }
            gVar.o(s1VarB);
            boolean z17 = req.getInteger(1) == 1;
            oh5.g gVar2 = lbVar.Z;
            if (z17) {
                ((WeImageView) ((oh5.n) gVar2).getValue()).setVisibility(0);
            } else {
                ((WeImageView) ((oh5.n) gVar2).getValue()).setVisibility(8);
            }
        }
    }
}
