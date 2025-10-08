package s03;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import vj.x9;

/* loaded from: classes7.dex */
public class f extends x9 implements i8 {

    /* renamed from: b, reason: collision with root package name */
    public final k f351341b;

    public f(k kVar) {
        this.f351341b = kVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
        com.tencent.mm.plugin.lite.ui.e eVar;
        k kVar = this.f351341b;
        if (kVar != null) {
            if (z16) {
                ((i) kVar).f351346a[0].dismiss();
                return;
            }
            i iVar = (i) kVar;
            if (iVar.f351347b[0] || (eVar = iVar.f351346a[0]) == null) {
                return;
            }
            eVar.show();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        this.f383329a.a(iEmojiInfo);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        this.f383329a.onHide();
    }
}
