package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import dl.f00;
import java.util.Map;

/* loaded from: classes7.dex */
public class vk implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rt f192894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f192895f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f192896g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f192897h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f192898i;

    public vk(ChattingItemDyeingTemplate chattingItemDyeingTemplate, com.tencent.mm.storage.i8 i8Var, rt rtVar, boolean z16, Map map, String str) {
        this.f192898i = chattingItemDyeingTemplate;
        this.f192893d = i8Var;
        this.f192894e = rtVar;
        this.f192895f = z16;
        this.f192896g = map;
        this.f192897h = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        nt0.n8.e().s(1176, this);
        rt rtVar = this.f192894e;
        Object tag = rtVar.O.getTag(R.id.k7s);
        com.tencent.mm.storage.i8 i8Var = this.f192893d;
        if (i8Var != tag) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingItemDyeingTemplate", "item msg(%s) has changed.", Long.valueOf(i8Var.getMsgId()));
            return;
        }
        String str2 = this.f192897h;
        boolean z16 = this.f192895f;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f192898i;
        if (i16 == 0 && i17 == 0) {
            mw0.i iVar = chattingItemDyeingTemplate.M;
            if (iVar != null) {
                iVar.f(str2, !z16);
                return;
            }
            return;
        }
        chattingItemDyeingTemplate.i1(rtVar, z16 ? 8 : 0, this.f192896g);
        tw4.u7.makeText(chattingItemDyeingTemplate.f190419s.g(), R.string.f48467hd0, 0).show();
        UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
        f00 f00Var = updateWxaOptionsEvent.f52268g;
        f00Var.f212766a = str2;
        f00Var.f212767b = z16 ? 2 : 1;
        f00Var.f212768c = 1;
        updateWxaOptionsEvent.e();
        nx4.c cVar = chattingItemDyeingTemplate.f190419s;
        if (cVar != null) {
            cVar.G();
        }
    }
}
