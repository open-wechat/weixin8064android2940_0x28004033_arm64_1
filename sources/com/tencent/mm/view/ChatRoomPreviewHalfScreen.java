package com.tencent.mm.view;

import android.content.Context;
import android.view.Window;
import com.tencent.mm.R;
import com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment;
import j15.i;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/tencent/mm/view/ChatRoomPreviewHalfScreen;", "Lcom/tencent/mm/ui/halfscreen/MMHalfScreenDialogFragment;", "Landroid/content/Context;", "activityContext", "Ll15/a;", "halfScreenParam", "<init>", "(Landroid/content/Context;Ll15/a;)V", "ui-selectcontact_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class ChatRoomPreviewHalfScreen extends MMHalfScreenDialogFragment {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomPreviewHalfScreen(Context activityContext, l15.a halfScreenParam) {
        super(activityContext, halfScreenParam);
        o.g(activityContext, "activityContext");
        o.g(halfScreenParam, "halfScreenParam");
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public i O(Context context) {
        o.g(context, "context");
        i iVar = new i(context, R.style.f49822jd);
        Window window = iVar.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return iVar;
    }

    @Override // com.tencent.mm.ui.halfscreen.MMHalfScreenDialogFragment
    public void c0(Window window) {
        o.g(window, "window");
        window.setWindowAnimations(R.style.f49676fg);
    }
}
