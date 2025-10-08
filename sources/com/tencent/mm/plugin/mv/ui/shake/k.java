package com.tencent.mm.plugin.mv.ui.shake;

import android.text.TextUtils;
import android.view.View;
import bv4.n0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.i72;
import wq4.j72;
import wq4.rh4;
import x50.o0;
import y50.r0;

/* loaded from: classes9.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142136d;

    public k(MusicMainUINew musicMainUINew) {
        this.f142136d = musicMainUINew;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MusicMainUINew musicMainUINew = this.f142136d;
        i72 i72VarA = musicMainUINew.F.a(musicMainUINew.getContext());
        rh4 rh4Var = new rh4();
        ArrayList arrayList2 = (ArrayList) musicMainUINew.f142095q;
        if (arrayList2.size() > 0) {
            xa3.u uVar = ((db3.e) arrayList2.get(0)).f209781d;
            xa3.t tVar = xa3.u.A;
            if (tVar.d(uVar) != null) {
                FinderObject finderObjectD = tVar.d(uVar);
                rh4Var.set(0, String.valueOf(finderObjectD.getId()));
                rh4Var.set(1, finderObjectD.getObjectNonceId());
                if (finderObjectD.getObjectDesc() != null && finderObjectD.getObjectDesc().getMedia() != null && finderObjectD.getObjectDesc().getMedia().size() > 0) {
                    rh4Var.set(2, finderObjectD.getObjectDesc().getMedia().getFirst().getThumbUrl() + finderObjectD.getObjectDesc().getMedia().getFirst().getThumb_url_token());
                }
                rh4Var.set(3, finderObjectD.getContact() != null ? finderObjectD.getContact().getNickname() : "");
            }
        }
        iv0.r rVar = musicMainUINew.f142092n;
        rh4Var.set(4, i72VarA.getString(1));
        rh4Var.set(5, i72VarA.getString(7));
        rh4Var.set(7, i72VarA.getString(9));
        rh4Var.set(8, Long.valueOf(i72VarA.getLong(11)));
        rh4Var.set(9, i72VarA.getString(13));
        rh4Var.set(10, Integer.valueOf(i72VarA.getInteger(14)));
        rh4Var.set(6, i72VarA.getString(12));
        rh4Var.set(12, ((j72) i72VarA.getCustom(17)) != null ? ((j72) i72VarA.getCustom(17)).getString(0) : "");
        if (!TextUtils.isEmpty(i72VarA.getString(18)) || rVar == null) {
            rh4Var.set(11, i72VarA.getString(18));
        } else {
            rh4Var.set(11, rVar.P);
        }
        d0 d0Var = d0.f142125a;
        d0.f142126b.f57403q = 0L;
        d0Var.a(255);
        ((o0) ((r0) n0.c(r0.class))).aa(rVar, i72VarA, musicMainUINew.getContext(), rh4Var);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/shake/MusicMainUINew$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
