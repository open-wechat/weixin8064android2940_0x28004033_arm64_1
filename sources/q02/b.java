package q02;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f332041d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar) {
        super(1);
        this.f332041d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!kotlin.jvm.internal.o.b(it.getTag(R.id.nwr), Integer.valueOf(R.raw.actionbar_icon_dark_add))) {
            return "";
        }
        String string = this.f332041d.getContext().getResources().getString(R.string.c98);
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
