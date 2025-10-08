package pt1;

import com.tencent.mm.plugin.emoji.model.v;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f330585d;

    /* renamed from: e */
    public final /* synthetic */ b f330586e;

    public a(b bVar, v vVar) {
        this.f330586e = bVar;
        this.f330585d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f330585d;
        if (vVar == null) {
            return;
        }
        b bVar = this.f330586e;
        bVar.getClass();
        bVar.f330588e = new f(vVar);
        bVar.notifyDataSetChanged();
    }
}
