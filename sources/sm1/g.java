package sm1;

import android.graphics.Color;
import android.widget.ImageView;
import com.tencent.mm.plugin.card.widget.MemberCardTopCropImageView;
import java.security.NoSuchAlgorithmException;
import wq4.br;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f357346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ br f357347e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, br brVar) {
        super(0);
        this.f357346d = iVar;
        this.f357347e = brVar;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        i iVar = this.f357346d;
        MemberCardTopCropImageView memberCardTopCropImageView = iVar.f357365n;
        if (memberCardTopCropImageView == null) {
            kotlin.jvm.internal.o.o("bgIv");
            throw null;
        }
        memberCardTopCropImageView.f90093e = is4.a.b(memberCardTopCropImageView.getContext(), 32);
        MemberCardTopCropImageView memberCardTopCropImageView2 = iVar.f357365n;
        if (memberCardTopCropImageView2 == null) {
            kotlin.jvm.internal.o.o("bgIv");
            throw null;
        }
        memberCardTopCropImageView2.f90092d = iVar.f357358d;
        memberCardTopCropImageView2.getLayoutParams().height = iVar.f357358d;
        if (memberCardTopCropImageView2 == null) {
            kotlin.jvm.internal.o.o("bgIv");
            throw null;
        }
        memberCardTopCropImageView2.setVisibility(0);
        ImageView imageView = iVar.f357366o;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("shadowBgIv");
            throw null;
        }
        imageView.setVisibility(0);
        br brVar = this.f357347e;
        String str = brVar.f395856i;
        if (str == null || str.length() == 0) {
            String str2 = brVar.f395855h;
            if (!(str2 == null || str2.length() == 0)) {
                if (memberCardTopCropImageView2 == null) {
                    kotlin.jvm.internal.o.o("bgIv");
                    throw null;
                }
                memberCardTopCropImageView2.setImageDrawable(e.a(Color.parseColor(brVar.f395855h)));
            }
        } else {
            if (memberCardTopCropImageView2 == null) {
                kotlin.jvm.internal.o.o("bgIv");
                throw null;
            }
            e.b(memberCardTopCropImageView2, brVar.f395856i, iVar.f357359e, iVar.f357358d);
        }
        return oh5.f0.f319900a;
    }
}
