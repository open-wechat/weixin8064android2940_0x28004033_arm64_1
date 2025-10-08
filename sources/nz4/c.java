package nz4;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.handoff.model.AbsHandOffFile;

/* loaded from: classes6.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f315641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(1);
        this.f315641d = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        jy4.e state = (jy4.e) obj;
        kotlin.jvm.internal.o.g(state, "state");
        s.e.a(state.a(jy4.p.class));
        if (((jy4.r) state.a(jy4.r.class)) != null) {
            d dVar = this.f315641d;
            AbsHandOffFile absHandOffFile = dVar.f315647d;
            if (absHandOffFile == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachHandOffUIC", "mHandOffFile is null", null);
            } else if (absHandOffFile.getFileStatus() != 1) {
                absHandOffFile.setFileStatus(1);
                AppCompatActivity activity = dVar.getActivity();
                kotlin.jvm.internal.o.g(activity, "activity");
                com.tencent.mm.pluginsdk.model.app.d dVarI3 = ((g) d05.z.f207384a.a(activity).a(g.class)).I3();
                if (dVarI3 != null) {
                    String str = dVarI3.field_fileFullPath;
                    int i16 = yy0.t1.f440489a;
                    if (str == null) {
                        str = "";
                    }
                    absHandOffFile.setFullPath(str);
                }
                mx2.i iVar = (mx2.i) bv4.n0.c(mx2.i.class);
                iVar.B9(absHandOffFile);
                iVar.qb(absHandOffFile);
            }
        }
        return oh5.f0.f319900a;
    }
}
