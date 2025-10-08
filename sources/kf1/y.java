package kf1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import xp4.m3;

/* loaded from: classes.dex */
public final class y implements m3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f289098a;

    public y(di5.l lVar) {
        this.f289098a = lVar;
    }

    @Override // xp4.m3
    public final void a(int i16) {
        try {
            m2.j("FlutterBizAudioInteractPlugin", "showAddContactDialog, res:" + i16, null);
            di5.l lVar = this.f289098a;
            if (i16 == 1) {
                m2.j("FlutterBizAudioInteractPlugin", "add OK, result send success", null);
                Result.Companion companion = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.TRUE)));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(Boolean.FALSE)));
            }
        } catch (Exception e16) {
            m2.e("FlutterBizAudioInteractPlugin", "showAddContactDialog, tingResult send exception e:" + e16.getMessage(), null);
        }
    }
}
