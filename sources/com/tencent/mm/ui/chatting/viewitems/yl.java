package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.Map;

/* loaded from: classes7.dex */
public class yl implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ String f193142d;

    /* renamed from: e */
    public final /* synthetic */ Map f193143e;

    /* renamed from: f */
    public final /* synthetic */ boolean f193144f;

    /* renamed from: g */
    public final /* synthetic */ boolean f193145g;

    /* renamed from: h */
    public final /* synthetic */ boolean f193146h;

    /* renamed from: i */
    public final /* synthetic */ View f193147i;

    /* renamed from: m */
    public final /* synthetic */ am f193148m;

    public yl(am amVar, String str, Map map, boolean z16, boolean z17, boolean z18, View view) {
        this.f193148m = amVar;
        this.f193142d = str;
        this.f193143e = map;
        this.f193144f = z16;
        this.f193145g = z17;
        this.f193146h = z18;
        this.f193147i = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        Resources resources;
        int i16;
        String str = this.f193142d;
        if (bu0.z.l(str)) {
            am amVar = this.f193148m;
            ChattingItemDyeingTemplate chattingItemDyeingTemplate = amVar.f190607e;
            String str2 = ChattingItemDyeingTemplate.f190406r1;
            if (chattingItemDyeingTemplate.V0(this.f193143e) && this.f193144f) {
                if (this.f193145g && this.f193146h) {
                    if (!((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) amVar.f190607e.f190419s.f315255c.a(hx4.h.class))).j0() || com.tencent.mm.sdk.platformtools.x8.K0(amVar.f190607e.N)) {
                        g4Var.d(0, amVar.f190607e.f190419s.q().getColor(R.color.a31), amVar.f190607e.f190419s.q().getString(R.string.hcf));
                    } else {
                        g4Var.d(0, amVar.f190607e.f190419s.q().getColor(R.color.a31), String.format(amVar.f190607e.f190419s.q().getString(R.string.hcg), amVar.f190607e.N));
                    }
                } else if (!((com.tencent.mm.ui.chatting.component.j0) ((hx4.h) amVar.f190607e.f190419s.f315255c.a(hx4.h.class))).j0() || com.tencent.mm.sdk.platformtools.x8.K0(amVar.f190607e.N)) {
                    g4Var.f(1, amVar.f190607e.f190419s.q().getString(R.string.hd6));
                } else {
                    g4Var.f(1, String.format(amVar.f190607e.f190419s.q().getString(R.string.hd7), amVar.f190607e.N));
                }
            }
        }
        boolean zFa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(str);
        View view = this.f193147i;
        if (zFa) {
            resources = view.getResources();
            i16 = R.string.hcr;
        } else {
            resources = view.getResources();
            i16 = R.string.hcp;
        }
        g4Var.add(0, 2, 0, resources.getString(i16));
    }
}
