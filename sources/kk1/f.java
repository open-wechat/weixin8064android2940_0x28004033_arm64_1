package kk1;

import android.view.LayoutInflater;
import com.tencent.mm.plugin.brandservice.ui.profile.BizContactInfoDialogFragment;
import com.tencent.mm.plugin.profile.ui.ContactInfoUI;
import com.tencent.mm.ui.vas.VASActivity;
import java.util.Objects;
import oh5.f0;

/* loaded from: classes9.dex */
public final class f implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ BizContactInfoDialogFragment f290833d;

    public f(BizContactInfoDialogFragment bizContactInfoDialogFragment) {
        this.f290833d = bizContactInfoDialogFragment;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LayoutInflater.Factory factory = (VASActivity) obj;
        if (factory instanceof j45.a) {
            e eVar = new e(this.f290833d);
            ContactInfoUI contactInfoUI = (ContactInfoUI) ((j45.a) factory);
            contactInfoUI.getClass();
            Objects.toString(eVar);
            contactInfoUI.T = eVar;
        }
        return f0.f319900a;
    }
}
