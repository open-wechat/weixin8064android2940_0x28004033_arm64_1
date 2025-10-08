package ib2;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.ui.sj;
import kotlin.jvm.internal.o;
import wa2.j;
import xd2.p;

/* loaded from: classes3.dex */
public final class a extends e {

    /* renamed from: q, reason: collision with root package name */
    public j f269158q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i16, Context context, int i17, String coverUrl) {
        super(context, i17, coverUrl, i16);
        o.g(context, "context");
        o.g(coverUrl, "coverUrl");
    }

    @Override // ib2.e
    public void c(boolean z16) {
        super.c(z16);
        if (getScene() == 0) {
            RelativeLayout relativeLayout = getViewBinding().f379659b.f379724a;
            o.f(relativeLayout, "getRoot(...)");
            this.f269158q = new j(relativeLayout);
            TextView pkNormalNickName = getViewBinding().f379665h;
            o.f(pkNormalNickName, "pkNormalNickName");
            sj.a(pkNormalNickName);
            ImageView pkNormalHead = getViewBinding().f379664g;
            o.f(pkNormalHead, "pkNormalHead");
            if (getMicType() != 4) {
                pkNormalNickName.setVisibility(8);
                pkNormalHead.setVisibility(8);
                return;
            }
            p bindLinkMicUser = getBindLinkMicUser();
            if (bindLinkMicUser != null) {
                g(bindLinkMicUser, pkNormalHead);
                pkNormalNickName.setText(bindLinkMicUser.f422722d);
            }
            pkNormalNickName.setVisibility(0);
            pkNormalHead.setVisibility(0);
        }
    }

    @Override // ib2.e
    public void d() throws Throwable {
        super.d();
        be2.a aVar = this.f269174p;
        be2.a aVar2 = be2.a.f14704h;
        if ((aVar != aVar2) || getScene() != 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getViewBinding().f379662e.getLayoutParams();
        layoutParams.width = this.f269174p == aVar2 ? is4.a.b(getContext(), 80) : 0;
        layoutParams.height = this.f269174p == aVar2 ? is4.a.b(getContext(), 80) : 0;
    }

    @Override // ib2.e, l92.e
    public o92.a getBattleResultWidgetCallback() {
        return this.f269158q;
    }
}
