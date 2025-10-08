package a50;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSucceedContactLogStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.Map;
import xp4.l3;

/* loaded from: classes.dex */
public class i1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ Bundle f1142e;

    /* renamed from: f */
    public final /* synthetic */ Map f1143f;

    /* renamed from: g */
    public final /* synthetic */ String f1144g;

    /* renamed from: h */
    public final /* synthetic */ WeakReference f1145h;

    /* renamed from: i */
    public final /* synthetic */ WeakReference f1146i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(j1 j1Var, int i16, l3 l3Var, Bundle bundle, Map map, String str, WeakReference weakReference, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f1142e = bundle;
        this.f1143f = map;
        this.f1144g = str;
        this.f1145h = weakReference;
        this.f1146i = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        String str = "";
        try {
            String string = this.f1142e.getString("send_msg_username", "");
            String str2 = (String) this.f1143f.get(this.f1144g + ".chatname");
            boolean z16 = x8.f182599a;
            if (str2 != null) {
                str = str2;
            }
            OpenIMSucceedContactLogStruct openIMSucceedContactLogStruct = new OpenIMSucceedContactLogStruct();
            openIMSucceedContactLogStruct.q(string);
            openIMSucceedContactLogStruct.f56878f = 2L;
            openIMSucceedContactLogStruct.f56879g = 2L;
            openIMSucceedContactLogStruct.f56882j = 1L;
            openIMSucceedContactLogStruct.k();
            ((o53.r) bv4.n0.c(o53.r.class)).Ra(str);
            ((a63.e) ((p53.j1) bv4.n0.c(p53.j1.class))).ga("link_jump_chat", this.f1143f, this.f1142e, this.f1145h, this.f1146i);
        } catch (Throwable unused) {
        }
    }
}
