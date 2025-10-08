package fh2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import di5.l;
import ea.k;
import g4.o1;
import g4.y0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes9.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f229327a;

    /* renamed from: b, reason: collision with root package name */
    public final View f229328b;

    /* renamed from: c, reason: collision with root package name */
    public final l f229329c;

    /* renamed from: d, reason: collision with root package name */
    public final TabLayout f229330d;

    /* renamed from: e, reason: collision with root package name */
    public final c f229331e;

    public d(MMActivity context, View rootView, ArrayList data, j parent, l onClickTabBlock) {
        ea.i iVarK;
        o.g(context, "context");
        o.g(rootView, "rootView");
        o.g(data, "data");
        o.g(parent, "parent");
        o.g(onClickTabBlock, "onClickTabBlock");
        this.f229327a = context;
        this.f229328b = rootView;
        this.f229329c = onClickTabBlock;
        this.f229331e = new c(this);
        TabLayout tabLayout = (TabLayout) rootView.findViewById(R.id.nv8);
        this.f229330d = tabLayout;
        if (data.size() <= 0) {
            if (tabLayout == null) {
                return;
            }
            tabLayout.setVisibility(8);
            return;
        }
        if (tabLayout != null) {
            tabLayout.setVisibility(0);
        }
        if (tabLayout != null) {
            tabLayout.n();
            int i16 = 0;
            for (Object obj : data) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    c0.p();
                    throw null;
                }
                gh2.a aVar = (gh2.a) obj;
                a aVar2 = new a(this, this.f229327a, tabLayout.l(), true);
                String string = aVar.f247113d.getString(1);
                string = string == null ? "" : string;
                TextView textView = aVar2.f229323d;
                if (textView != null) {
                    textView.setText(string);
                }
                aVar2.f229322c = i16;
                aVar.f247113d.getInteger(0);
                int size = data.size();
                Context context2 = aVar2.f229320a;
                int iB = is4.a.b(context2, 12);
                int iB2 = is4.a.b(context2, 8);
                int iB3 = is4.a.b(context2, 12);
                int iB4 = is4.a.b(context2, 8);
                int i18 = aVar2.f229322c;
                if (i18 == 0) {
                    iB = is4.a.b(context2, 24);
                } else if (i18 == size - 1) {
                    iB3 = is4.a.b(context2, 24);
                }
                ea.i iVar = aVar2.f229321b;
                k kVar = iVar.f219942h;
                WeakHashMap weakHashMap = o1.f235921a;
                y0.k(kVar, iB, iB2, iB3, iB4);
                tabLayout.d(iVar, false);
                i16 = i17;
            }
            tabLayout.K.clear();
            tabLayout.a(this.f229331e);
            TabLayout tabLayout2 = this.f229330d;
            if (tabLayout2 == null || (iVarK = tabLayout2.k(0)) == null || iVarK.a()) {
                return;
            }
            iVarK.b();
        }
    }
}
