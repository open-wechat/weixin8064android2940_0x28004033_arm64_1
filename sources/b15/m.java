package b15;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f11129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar) {
        super(0);
        this.f11129d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = q.f11133i;
        String str = this.f11129d.f11135b ? "find_friends_by_ting_play_state" : "find_friends_by_ting";
        m2.j("MicroMsg.TingEntryPreferenceMgr", "mCurrentTingEntryKey: ".concat(str), null);
        return str;
    }
}
