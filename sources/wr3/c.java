package wr3;

import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import nt0.y7;
import rt.z;

/* loaded from: classes4.dex */
public final class c implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f416796a;

    public c(d avatarElement) {
        kotlin.jvm.internal.o.g(avatarElement, "avatarElement");
        this.f416796a = new WeakReference(avatarElement);
    }

    @Override // nt0.y7
    public void a(String reqUsername, boolean z16) {
        d dVar;
        SnsMethodCalculate.markStartTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement$AdGetContactCallBack");
        m2.j("AdItemElement.AvatarElement", "getContactCallBack, username=" + reqUsername + ", succ=" + z16, null);
        if (z16) {
            if (!(reqUsername == null || reqUsername.length() == 0) && (dVar = (d) this.f416796a.get()) != null) {
                SnsMethodCalculate.markStartTimeMs("updateAvatarAfterGetContact", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
                kotlin.jvm.internal.o.g(reqUsername, "reqUsername");
                String strL = ((ur3.b) dVar.f416798c).l();
                vr3.n nVar = dVar.f416797b;
                nVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                SnsAvatarImageView snsAvatarImageView = nVar.f385664b;
                SnsMethodCalculate.markEndTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
                m2.j("AdItemElement.AvatarElement", "updateAvatarAfterGetContact, reqUsername=" + reqUsername + ", curUsername=" + strL, null);
                if (kotlin.jvm.internal.o.b(reqUsername, strL) && snsAvatarImageView != null) {
                    ((w) ((z) n0.c(z.class))).aa(snsAvatarImageView, strL);
                }
                SnsMethodCalculate.markEndTimeMs("updateAvatarAfterGetContact", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
            }
        }
        SnsMethodCalculate.markEndTimeMs("getContactCallBack", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement$AdGetContactCallBack");
    }
}
