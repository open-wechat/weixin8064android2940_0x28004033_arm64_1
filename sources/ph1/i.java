package ph1;

import android.content.Context;
import com.tencent.mm.plugin.backup.roambackup.ui.component.BackedUpConversationAdapter;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackedUpConversationAdapter f327199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f327200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f327201f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(BackedUpConversationAdapter backedUpConversationAdapter, String str, Context context) {
        super(0);
        this.f327199d = backedUpConversationAdapter;
        this.f327200e = str;
        this.f327201f = context;
    }

    @Override // di5.a
    public Object invoke() {
        BackedUpConversationAdapter backedUpConversationAdapter = this.f327199d;
        HashMap map = backedUpConversationAdapter.spannedName;
        hh1.i iVar = hh1.i.f261624a;
        Context context = this.f327201f;
        String str = this.f327200e;
        map.put(str, iVar.c(context, str));
        backedUpConversationAdapter.notifyUserdataChanged(str);
        return oh5.f0.f319900a;
    }
}
