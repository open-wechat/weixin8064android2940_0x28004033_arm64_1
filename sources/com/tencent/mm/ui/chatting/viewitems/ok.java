package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class ok implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f191994d;

    public ok(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f191994d = chattingItemDyeingTemplate;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f191994d;
        if (chattingItemDyeingTemplate.f190415l1 == null) {
            chattingItemDyeingTemplate.f190415l1 = tw4.e1.O(chattingItemDyeingTemplate.f190419s.g(), chattingItemDyeingTemplate.f190419s.g().getString(R.string.f46545yv), 3, chattingItemDyeingTemplate.f190419s.g().getString(R.string.f48468hd1), true, false, new nk(this));
        }
        chattingItemDyeingTemplate.f190415l1.show();
    }
}
