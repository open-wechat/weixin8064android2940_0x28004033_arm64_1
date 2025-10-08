package lq;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.y2;
import oh5.f0;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public final class f implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f299202a;

    public f(n nVar) {
        this.f299202a = nVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        n nVar;
        boolean z16;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        n nVar2 = this.f299202a;
        m2.j(nVar2.f299214d, "CgiBackupEmojiOperate onResult: errType=" + i16 + ", errCode=" + i17, null);
        if (i16 == 0 && i17 == 0) {
            n.a(nVar2, true);
        } else {
            Activity activity = nVar2.f299211a;
            if (i17 != -2049) {
                EmojiInfo emojiInfo = nVar2.f299213c;
                if (i17 != -434) {
                    g0.INSTANCE.c(10431, 0, emojiInfo.getMd5(), emojiInfo.field_designerID, emojiInfo.field_groupId, 1, 3, Integer.valueOf(emojiInfo.field_size), nVar2.f299212b, emojiInfo.field_activityid);
                    String str = fVar.f66522c;
                    e1.r(activity, !(str == null || str.length() == 0) ? fVar.f66522c : activity.getString(R.string.buj), "");
                    z16 = false;
                    nVar = nVar2;
                } else {
                    nVar = nVar2;
                    z16 = false;
                    m2.j(nVar.f299214d, "[cpan] save emoji onSceneEnd error over size.", null);
                    j1.u().d().x(y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN, Boolean.TRUE);
                    e1.j(nVar.f299211a, R.string.c0g, R.string.f46357tj, R.string.byz, R.string.f46319sg, new j(nVar), k.f299207d);
                    g0.INSTANCE.c(10431, 0, emojiInfo.getMd5(), emojiInfo.field_designerID, emojiInfo.field_groupId, 1, 1, Integer.valueOf(emojiInfo.field_size), nVar.f299212b, emojiInfo.field_activityid);
                }
            } else {
                nVar = nVar2;
                z16 = false;
                String string = activity.getString(R.string.bul);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                com.tencent.mm.ui.widget.dialog.g0 g0VarX = e1.x(activity, string, "", activity.getString(R.string.by_), null);
                if (g0VarX != null) {
                    g0VarX.show();
                }
            }
            n.a(nVar, z16);
        }
        return f0.f319900a;
    }
}
