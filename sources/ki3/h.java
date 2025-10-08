package ki3;

import android.os.Bundle;
import com.tencent.mm.api.IEmojiInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import vj.w9;

/* loaded from: classes3.dex */
public final class h implements w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f290067a;

    public h(i iVar) {
        this.f290067a = iVar;
    }

    @Override // vj.w9
    public void a(IEmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditorVideoPluginLayoutNew", "[onSelectedEmoji] emojiInfo:%s", emojiInfo);
        if (emojiInfo.m0() == null) {
            emojiInfo.T0(emojiInfo.getMd5(), "");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("PARAM_EDIT_EMOJI_INFO", emojiInfo);
        i iVar = this.f290067a;
        iVar.f289929d.l(ui3.y.f373212e2, bundle);
        qe0.u0 u0Var = iVar.f290085h;
        if (u0Var != null) {
            qe0.p pVar = qe0.p.f335925d;
            qe0.z zVar = u0Var.f335957i;
            zVar.getClass();
            String str = "EMOJI_" + System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoDataModel", "addEmojiData >> type: " + pVar + ", editId: " + str, null);
            LinkedList linkedList = zVar.f335988a;
            qe0.l lVar = qe0.l.f335906h;
            linkedList.add(new qe0.k(lVar, str));
            zVar.f335994g.put(str, new qe0.m(lVar, pVar, emojiInfo, null, null));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveEditPhotoStateModel", "addEmoji >> " + pVar + ' ' + str, null);
            kotlinx.coroutines.l.d(u0Var.f335961p, null, null, new qe0.e0(u0Var, u0Var.J3(new ArrayList()), str, null), 3, null);
        }
        onHide();
    }

    @Override // vj.w9
    public void onHide() {
        this.f290067a.A().b(false);
    }
}
