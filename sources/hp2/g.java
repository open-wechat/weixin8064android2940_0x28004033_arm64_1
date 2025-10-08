package hp2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class g implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f264178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f264179e;

    public g(List list, AppCompatActivity appCompatActivity) {
        this.f264178d = list;
        this.f264179e = appCompatActivity;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        if (g4Var == null || !g4Var.z()) {
            return;
        }
        for (f fVar : this.f264178d) {
            int i16 = fVar.f264173b;
            if (i16 <= 0) {
                i16 = R.color.FG_0;
            }
            int i17 = fVar.f264172a;
            int iIntValue = fVar.f264174c;
            if (iIntValue <= 0) {
                Integer num = (Integer) j.f264187b.get(Integer.valueOf(i17));
                iIntValue = num != null ? num.intValue() : 0;
            }
            Object obj = u3.j.f369215a;
            AppCompatActivity appCompatActivity = this.f264179e;
            g4Var.d(i17, u3.f.a(appCompatActivity, i16), appCompatActivity.getResources().getString(iIntValue));
        }
    }
}
