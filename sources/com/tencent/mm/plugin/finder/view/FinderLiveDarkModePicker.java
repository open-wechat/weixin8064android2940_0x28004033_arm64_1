package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderLiveDarkModePicker;", "Lcom/tencent/mm/ui/widget/picker/CustomOptionPickNew;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class FinderLiveDarkModePicker extends CustomOptionPickNew {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f123399i = 0;

    public FinderLiveDarkModePicker(Context context) {
        super(new ContextThemeWrapper(context, R.style.f50280ve));
    }

    @Override // com.tencent.mm.ui.widget.picker.CustomOptionPickNew
    public void b() throws Resources.NotFoundException {
        uy0.a aVar = new uy0.a(getContext(), new vb(this));
        int i16 = this.f198806h;
        vy0.a aVar2 = aVar.f376848a;
        aVar2.f387158e = i16;
        Context context = getContext();
        Object obj = u3.j.f369215a;
        aVar2.f387165l = u3.f.a(context, R.color.FG_3);
        xy0.e eVar = this.f198803e;
        aVar.a(eVar);
        setDividerHeight(getContext().getResources().getDimensionPixelSize(R.dimen.f36949pc));
        setItemHeight(getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz));
        setDividerColor(u3.f.a(getContext(), R.color.FG_3));
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        xy0.i iVar = eVar.f428315p;
        iVar.f428324b.setPadding(0, dimensionPixelSize, 0, dimensionPixelSize2);
        WheelView wheelView = iVar.f428324b;
        wheelView.e(u3.f.a(getContext(), R.color.FG_0));
        wheelView.f68199d = getContext().getResources().getDimensionPixelSize(R.dimen.f36506cn);
        wheelView.invalidate();
    }

    public FinderLiveDarkModePicker(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.f50280ve), attributeSet);
    }

    public FinderLiveDarkModePicker(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
