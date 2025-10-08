package com.tencent.mm.plugin.webview.emojistore;

import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.PreEmotionSearchEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ro;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import rg0.j1;

/* loaded from: classes.dex */
public class b implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final a f172003d = new a(this, null);

    public b() {
        final b0 b0Var = b0.f50648d;
        new IListener<PreEmotionSearchEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.emojistore.EmojiStoreWebViewLogic$1
            {
                this.__eventId = 1238741578;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws NoSuchAlgorithmException {
                PreEmotionSearchEvent preEmotionSearchEvent = (PreEmotionSearchEvent) iEvent;
                if (!(preEmotionSearchEvent instanceof PreEmotionSearchEvent)) {
                    return false;
                }
                a aVar = this.f171996d.f172003d;
                ro roVar = preEmotionSearchEvent.f51970g;
                int i16 = roVar.f214005b;
                String str = roVar.f214004a;
                String str2 = roVar.f214006c;
                roVar.getClass();
                aVar.a(i16, str, str2, 0, 0L);
                return true;
            }
        }.alive();
    }

    public static int a(Map map, String str, int i16) {
        String strB = b(map, str);
        return x8.K0(strB) ? i16 : x8.O(strB, 0);
    }

    public static String b(Map map, String str) {
        return (!map.containsKey(str) || map.get(str) == null) ? "" : map.get(str).toString();
    }

    public boolean c(Map map) {
        m2.j("MicroMsg.emoji.EmojiStoreWebViewLogic", "getSearchEmotionData: %s", map.toString());
        String strB = b(map, "keyword");
        String strB2 = b(map, "nextPageBuffer");
        int iA = a(map, "type", 0);
        int iA2 = a(map, "webview_instance_id", 0);
        String strB3 = b(map, "searchID");
        this.f172003d.a(iA, strB, strB2, iA2, x8.K0(strB3) ? 0L : Long.valueOf(strB3).longValue());
        return false;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof c) {
            j1.d().s(234, this);
            a aVar = this.f172003d;
            aVar.f172000d = false;
            c cVar = (c) n1Var;
            if (i16 == 0 && i17 == 0) {
                aVar.f172001e = true;
            } else {
                aVar.f172001e = false;
                h8.a(cVar.f172009i).x6("{}", cVar.f172010m, "", 0L);
            }
            h8.a(cVar.f172009i).x6(cVar.K().f416063d, cVar.f172010m, yy0.j1.f(cVar.K().f416064e), cVar.K().f416065f);
        }
    }
}
