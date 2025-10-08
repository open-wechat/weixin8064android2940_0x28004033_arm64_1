package y42;

import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes2.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f429593a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f429594b;

    /* renamed from: c, reason: collision with root package name */
    public String f429595c;

    /* renamed from: d, reason: collision with root package name */
    public int f429596d = R.raw.icons_filled_link;

    /* renamed from: e, reason: collision with root package name */
    public int f429597e = R.color.f35342m;

    public boolean a() {
        CharSequence charSequence = this.f429593a;
        if (!(charSequence == null || charSequence.length() == 0)) {
            return false;
        }
        CharSequence charSequence2 = this.f429594b;
        return charSequence2 == null || charSequence2.length() == 0;
    }

    public final void b(FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        CharSequence charSequence = this.f429593a;
        if (charSequence == null || charSequence.length() == 0) {
            CharSequence charSequence2 = this.f429594b;
            if (charSequence2 == null || charSequence2.length() == 0) {
                String wording = jumpInfo.getWording();
                if (!(wording == null || wording.length() == 0)) {
                    this.f429593a = jumpInfo.getWording();
                }
            }
        }
        String str = this.f429595c;
        if (str == null || str.length() == 0) {
            String icon_url = jumpInfo.getIcon_url();
            if (icon_url == null || icon_url.length() == 0) {
                return;
            }
            this.f429595c = jumpInfo.getIcon_url();
        }
    }
}
