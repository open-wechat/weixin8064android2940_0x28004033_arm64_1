package g44;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.m2;
import xu0.k;

/* loaded from: classes9.dex */
public final class h implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f236062a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f236063b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f236064c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f236065d;

    public h(int i16, MultiTaskInfo multiTaskInfo, b bVar, j jVar) {
        this.f236062a = i16;
        this.f236063b = multiTaskInfo;
        this.f236064c = bVar;
        this.f236065d = jVar;
    }

    @Override // xu0.k
    public final void a(String str, View view, Bitmap bitmap, Object[] objArr) {
        StringBuilder sb6 = new StringBuilder("load snapshots done ");
        sb6.append(this.f236062a);
        sb6.append(' ');
        MultiTaskInfo multiTaskInfo = this.f236063b;
        sb6.append(multiTaskInfo.field_id);
        sb6.append(' ');
        sb6.append(bitmap);
        m2.j("MicroMsg.TaskBarSectionOtherViewBaseHelper", sb6.toString(), null);
        b bVar = this.f236064c;
        bVar.f236045e.post(new g(bitmap, bVar, multiTaskInfo, this.f236065d));
    }
}
