package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingAvatarImageView f190333d;

    public d(ChattingAvatarImageView chattingAvatarImageView) {
        this.f190333d = chattingAvatarImageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.ChattingAvatarImageView", "revokeTv onClick!!", null);
        int i16 = ChattingAvatarImageView.f190272p;
        ChattingAvatarImageView chattingAvatarImageView = this.f190333d;
        ge3.b bVar = chattingAvatarImageView.f144092h;
        if (bVar != null) {
            ge3.j jVar = (ge3.j) bVar;
            fe3.c cVar = jVar.f237793c;
            if (cVar == null || cVar.f228415e == null) {
                z16 = false;
            } else {
                de3.j jVar2 = (de3.j) n0.c(de3.j.class);
                fe3.c cVar2 = jVar.f237793c;
                ((ce3.l) jVar2).ga(cVar2.f228415e, 3, cVar2.f228413c);
                Context context = ((View) jVar.f237791a).getContext();
                int i17 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.f198353c = a3.f181960a.getString(R.string.bre);
                b4Var.b(R.raw.check_mark_regular);
                b4Var.c();
                z16 = true;
            }
            if (z16) {
                m2.j("MicroMsg.ChattingAvatarImageView", "onClick RevokePat succeed!!", null);
                chattingAvatarImageView.f144093i.dismiss();
                ((ge3.j) chattingAvatarImageView.f144092h).a();
                ((ge3.j) chattingAvatarImageView.f144092h).b();
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/view/ChattingAvatarImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
