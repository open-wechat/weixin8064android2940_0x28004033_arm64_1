package k55;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a */
    public final k0 f286496a;

    /* renamed from: b */
    public final PopupWindow f286497b;

    /* renamed from: c */
    public int f286498c;

    /* renamed from: d */
    public int f286499d;

    /* renamed from: e */
    public final RecyclerView f286500e;

    /* renamed from: f */
    public final i f286501f;

    /* renamed from: g */
    public final List f286502g;

    /* renamed from: h */
    public final ImageView f286503h;

    public m(k0 selectableEditTextHelper, Context context) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(selectableEditTextHelper, "selectableEditTextHelper");
        this.f286496a = selectableEditTextHelper;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bon, (ViewGroup) null);
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f286498c = viewInflate.getMeasuredWidth();
        this.f286499d = viewInflate.getMeasuredHeight();
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, false);
        this.f286497b = popupWindow;
        popupWindow.setClippingEnabled(false);
        View viewFindViewById = viewInflate.findViewById(R.id.m8z);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f286500e = recyclerView;
        Context context2 = selectableEditTextHelper.f286471g;
        recyclerView.setLayoutManager(new LinearLayoutManager(context2, 0, false));
        LinkedList linkedList = new LinkedList();
        String string = context2.getResources().getString(R.string.gv0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        linkedList.add(new t(string, 1, 4));
        Context context3 = selectableEditTextHelper.f286471g;
        String string2 = context3.getResources().getString(android.R.string.selectAll);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        linkedList.add(new t(string2, android.R.id.selectAll, 12));
        String string3 = context3.getResources().getString(android.R.string.cut);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        linkedList.add(new t(string3, android.R.id.cut, 9));
        String string4 = context3.getResources().getString(android.R.string.copy);
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        linkedList.add(new t(string4, android.R.id.copy, 9));
        String string5 = context3.getResources().getString(android.R.string.paste);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        linkedList.add(new t(string5, android.R.id.paste));
        this.f286502g = linkedList;
        i iVar = new i(linkedList, new k(this), selectableEditTextHelper.f286470f);
        this.f286501f = iVar;
        recyclerView.setAdapter(iVar);
        androidx.recyclerview.widget.i0 i0Var = new androidx.recyclerview.widget.i0(context2, 0);
        i0Var.h(new ColorDrawable(context2.getResources().getColor(R.color.uu)));
        recyclerView.N(i0Var);
        View viewFindViewById2 = viewInflate.findViewById(R.id.co5);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f286503h = (ImageView) viewFindViewById2;
    }

    /* JADX WARN: Removed duplicated region for block: B:308:0x0166 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x01a8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 953
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k55.m.a():void");
    }
}
