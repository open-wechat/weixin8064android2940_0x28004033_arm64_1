package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.tencent.mm.R;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/UserRelationshipTagTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class UserRelationshipTagTextView extends AppCompatTextView {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f123775g = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationshipTagTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
    }

    public final void a(ar tagType, String str) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(tagType, "tagType");
        switch (tagType.ordinal()) {
            case 1:
                if (str == null) {
                    str = getResources().getString(R.string.f6n);
                }
                setText(str);
                setTextColor(getResources().getColor(R.color.adj, null));
                break;
            case 2:
                if (str == null) {
                    str = getResources().getString(R.string.f6l);
                }
                setText(str);
                setTextColor(getResources().getColor(R.color.f35342m, null));
                break;
            case 3:
                if (str == null) {
                    str = getResources().getString(R.string.f6m);
                }
                setText(str);
                setTextColor(getResources().getColor(R.color.f35342m, null));
                break;
            case 4:
                if (str == null) {
                    str = "";
                }
                setText(str);
                setTextColor(getResources().getColor(R.color.FG_2, null));
                break;
            case 5:
                if (str == null) {
                    str = getResources().getString(R.string.cpv);
                }
                setText(str);
                setTextColor(getResources().getColor(R.color.f35342m, null));
                break;
            case 6:
                if (str == null) {
                    str = "";
                }
                setText(str);
                setTextColor(getResources().getColor(R.color.f35342m, null));
                break;
            default:
                setText("");
                break;
        }
    }

    public final void f(int i16) throws Resources.NotFoundException {
        String string = getResources().getString(R.string.f47952lp1, com.tencent.mm.plugin.finder.assist.w2.i(i16));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        a(ar.f123835g, string);
    }

    public final void g(int i16) throws Resources.NotFoundException {
        String string = getResources().getString(R.string.f47953lp2, com.tencent.mm.plugin.finder.assist.w2.i(i16));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        a(ar.f123835g, string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRelationshipTagTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
    }
}
