package com.tencent.mm.ui.chatting.viewitems;

import android.view.MenuItem;
import java.util.Map;

/* loaded from: classes7.dex */
public class ij implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f191499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mw0.h f191500e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f191501f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191502g;

    public ij(ChattingItemDyeingTemplate chattingItemDyeingTemplate, Map map, mw0.h hVar, String str) {
        this.f191502g = chattingItemDyeingTemplate;
        this.f191499d = map;
        this.f191500e = hVar;
        this.f191501f = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        String str = this.f191501f;
        Map map = this.f191499d;
        mw0.h hVar = this.f191500e;
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191502g;
        if (itemId == 3) {
            chattingItemDyeingTemplate.getClass();
            chattingItemDyeingTemplate.Z0(map, hVar, str, true, hVar.f307372f, false);
        } else {
            if (itemId != 4) {
                return;
            }
            chattingItemDyeingTemplate.getClass();
            chattingItemDyeingTemplate.Z0(map, hVar, str, false, hVar.f307372f, false);
        }
    }
}
