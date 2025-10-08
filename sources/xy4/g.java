package xy4;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.e2;
import java.util.ArrayList;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes7.dex */
public final class g extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f428417d;

    /* renamed from: e, reason: collision with root package name */
    public final e2 f428418e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f428419f;

    /* renamed from: g, reason: collision with root package name */
    public di5.q f428420g;

    /* renamed from: h, reason: collision with root package name */
    public fs2.q f428421h;

    /* renamed from: i, reason: collision with root package name */
    public final x0 f428422i;

    public g(Activity context, e2 e2Var) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f428417d = context;
        this.f428418e = e2Var;
        this.f428419f = new ArrayList();
        this.f428422i = y0.b();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        m2.j("MicroMsg.FTSMultiAllResultAdapter", "getItemCount >> " + this.f428419f.size(), null);
        return this.f428419f.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((yy4.h) this.f428419f.get(i16)).f440601a.f428394d;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x00a0. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0527  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r22, int r23) {
        /*
            Method dump skipped, instructions count: 1578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xy4.g.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        a aVar = a.f428390e;
        boolean z16 = true;
        if (i16 != 2) {
            a aVar2 = a.f428390e;
            if (i16 != 3) {
                z16 = false;
            }
        }
        if (z16) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bci, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new r(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.bcj, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new s(viewInflate2);
    }
}
