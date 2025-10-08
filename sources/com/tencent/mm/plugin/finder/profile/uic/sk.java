package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class sk extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f117331d;

    /* renamed from: e */
    public final /* synthetic */ g4 f117332e;

    /* renamed from: f */
    public final /* synthetic */ il f117333f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk(int i16, g4 g4Var, il ilVar) {
        super(2);
        this.f117331d = i16;
        this.f117332e = g4Var;
        this.f117333f = ilVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue > this.f117331d) {
            Iterator it = this.f117333f.B3().iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                }
                if (((sf2.j5) it.next()).getItemId() == jLongValue) {
                    break;
                }
                i16++;
            }
            this.f117332e.C3(i16, R.id.rlb);
        }
        return oh5.f0.f319900a;
    }
}
