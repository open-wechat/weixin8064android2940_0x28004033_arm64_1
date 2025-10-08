package b45;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class w2 implements n7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f12427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xp4.h1 f12428b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HashMap f12429c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f12430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f12432f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f12433g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12434h;

    public w2(SelectConversationUI selectConversationUI, Intent intent, xp4.h1 h1Var, HashMap map, boolean z16, String str, String str2, String str3) {
        this.f12434h = selectConversationUI;
        this.f12427a = intent;
        this.f12428b = h1Var;
        this.f12429c = map;
        this.f12430d = z16;
        this.f12431e = str;
        this.f12432f = str2;
        this.f12433g = str3;
    }

    @Override // b45.n7
    public void a() {
        this.f12427a.putExtra("KShowTodoIntroduceView", 1);
        SelectConversationUI selectConversationUI = this.f12434h;
        Intent intent = this.f12427a;
        xp4.h1 h1Var = this.f12428b;
        HashMap map = this.f12429c;
        boolean z16 = this.f12430d;
        String str = this.f12431e;
        String str2 = this.f12432f;
        String str3 = this.f12433g;
        int i16 = SelectConversationUI.f197614v2;
        selectConversationUI.s7(intent, h1Var, map, z16, str, str2, str3);
    }
}
