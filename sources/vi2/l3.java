package vi2;

import android.content.DialogInterface;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import wq4.uu0;

/* loaded from: classes2.dex */
public final class l3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382303d;

    public l3(PostMainUIC postMainUIC) {
        this.f382303d = postMainUIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        uu0 uu0Var;
        PostMainUIC postMainUIC = this.f382303d;
        FinderItem finderItemK = postMainUIC.N3().k();
        if (finderItemK == null) {
            return;
        }
        String strI = postMainUIC.N3().i();
        String strL = postMainUIC.N3().l();
        int iG = postMainUIC.N3().g();
        byte[] byteArray = postMainUIC.N3().f264202c.getByteArray("VIDEO_COVER_INFO_WRAP");
        uu0 uu0Var2 = null;
        if (byteArray != null) {
            uu0 uu0Var3 = new uu0();
            uu0Var3.parseFrom(byteArray);
            uu0Var = uu0Var3;
        } else {
            uu0Var = null;
        }
        String strN = postMainUIC.N3().n();
        int intExtra = postMainUIC.N3().f264200a.getIntExtra("VIDEO_SHARE_COVER_STYLE", 0);
        byte[] byteArrayExtra = postMainUIC.N3().f264200a.getByteArrayExtra("VIDEO_SHARE_COVER_INFO_WRAP");
        if (byteArrayExtra != null) {
            uu0Var2 = new uu0();
            uu0Var2.parseFrom(byteArrayExtra);
        }
        postMainUIC.l4("");
        d05.e.launch$default(postMainUIC, null, null, new f3(postMainUIC, finderItemK, strI, strL, uu0Var, iG, strN, uu0Var2, intExtra, null), 3, null);
    }
}
