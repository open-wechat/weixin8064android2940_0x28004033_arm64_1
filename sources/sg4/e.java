package sg4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class e implements wg4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ tg4.i f356060a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f356061b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f356062c;

    public e(i iVar, tg4.i iVar2, boolean z16) {
        this.f356062c = iVar;
        this.f356060a = iVar2;
        this.f356061b = z16;
    }

    @Override // wg4.g
    public void e(int i16, String str) {
        m2.j("MicroMsg.PluginWalletLock", "prepare onFinish, errCode: %d, errMsg: %s", Integer.valueOf(i16), str);
        if (this.f356062c.f356072i) {
            m2.j("MicroMsg.PluginWalletLock", "prepare onFinish, isCancel, ignore callback", null);
            return;
        }
        tg4.i iVar = this.f356060a;
        if (i16 == 0) {
            iVar.onPrepare(0, "");
            return;
        }
        String string = a3.f181960a.getString(R.string.knq);
        if (this.f356061b) {
            string = a3.f181960a.getString(R.string.n2u);
        }
        iVar.onPrepare(-1, string);
    }
}
