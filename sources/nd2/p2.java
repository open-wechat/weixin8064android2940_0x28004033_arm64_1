package nd2;

import android.view.MenuItem;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import wq4.dp1;
import wq4.qx1;
import zd2.e5;

/* loaded from: classes.dex */
public final class p2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f310214d;

    public p2(x2 x2Var) {
        this.f310214d = x2Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        LiveMutableData liveMutableData = ((e5) this.f310214d.f310257b.a(e5.class)).f443750f;
        qx1 qx1Var = new qx1();
        qx1Var.set(0, Integer.valueOf(TXLivePluginDef.ErrorCode.CODE_PARAMTYPEERROR));
        dp1 dp1Var = new dp1();
        dp1Var.set(2, FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        dp1Var.set(3, "desc");
        qx1Var.set(2, new com.tencent.mm.protobuf.g(dp1Var.toByteArray()));
        liveMutableData.postValue(qx1Var.toByteArray());
        return true;
    }
}
