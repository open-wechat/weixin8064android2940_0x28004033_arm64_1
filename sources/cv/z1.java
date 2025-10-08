package cv;

import com.tencent.mm.R;
import com.tencent.pigeon.biz.BizShareInfo;
import com.tencent.pigeon.biz.BizShareInfoType;
import tw4.g4;
import tw4.o4;

/* loaded from: classes7.dex */
public final class z1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizShareInfo f206376d;

    public z1(BizShareInfo bizShareInfo) {
        this.f206376d = bizShareInfo;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.h(1, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hr_), R.raw.icons_filled_share, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.f35342m));
        Long shareType = this.f206376d.getShareType();
        if (shareType != null && ((int) shareType.longValue()) == BizShareInfoType.TYPE_IMAGE.ordinal()) {
            return;
        }
        g4Var.h(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0);
    }
}
