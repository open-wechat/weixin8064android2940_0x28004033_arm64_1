package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class dk implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChattingItemDyeingTemplate f190824a;

    public dk(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
        this.f190824a = chattingItemDyeingTemplate;
    }

    @Override // a65.a
    public Object call(Object obj) {
        final e65.b bVarB = e65.u.b();
        ChattingItemDyeingTemplate chattingItemDyeingTemplate = this.f190824a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = chattingItemDyeingTemplate.f190420t;
        if (r3Var != null && r3Var.isShowing()) {
            chattingItemDyeingTemplate.f190420t.dismiss();
        }
        chattingItemDyeingTemplate.f190420t = tw4.e1.P(chattingItemDyeingTemplate.f190419s.g(), chattingItemDyeingTemplate.f190419s.q().getString(R.string.f46545yv), chattingItemDyeingTemplate.f190419s.q().getString(R.string.f46576zq), true, true, new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.ui.chatting.viewitems.dk$$a
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                bVarB.a(new b(0, "cancel by user"));
            }
        });
        chattingItemDyeingTemplate.W = true;
        return null;
    }
}
