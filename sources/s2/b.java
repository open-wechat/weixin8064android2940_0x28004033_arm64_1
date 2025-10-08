package s2;

import android.R;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import z1.g;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public g f351470a;

    /* renamed from: b, reason: collision with root package name */
    public di5.a f351471b;

    /* renamed from: c, reason: collision with root package name */
    public di5.a f351472c;

    /* renamed from: d, reason: collision with root package name */
    public di5.a f351473d;

    /* renamed from: e, reason: collision with root package name */
    public di5.a f351474e;

    public b(g rect, di5.a aVar, di5.a aVar2, di5.a aVar3, di5.a aVar4, int i16, i iVar) {
        rect = (i16 & 1) != 0 ? g.f441012e : rect;
        aVar = (i16 & 2) != 0 ? null : aVar;
        aVar2 = (i16 & 4) != 0 ? null : aVar2;
        aVar3 = (i16 & 8) != 0 ? null : aVar3;
        aVar4 = (i16 & 16) != 0 ? null : aVar4;
        o.g(rect, "rect");
        this.f351470a = rect;
        this.f351471b = aVar;
        this.f351472c = aVar2;
        this.f351473d = aVar3;
        this.f351474e = aVar4;
    }

    public final boolean a(ActionMode actionMode, MenuItem menuItem) {
        o.d(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            di5.a aVar = this.f351471b;
            if (aVar != null) {
                aVar.invoke();
            }
        } else if (itemId == 1) {
            di5.a aVar2 = this.f351472c;
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (itemId == 2) {
            di5.a aVar3 = this.f351473d;
            if (aVar3 != null) {
                aVar3.invoke();
            }
        } else {
            if (itemId != 3) {
                return false;
            }
            di5.a aVar4 = this.f351474e;
            if (aVar4 != null) {
                aVar4.invoke();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    public final boolean b(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (this.f351471b != null) {
            menu.add(0, 0, 0, R.string.copy).setShowAsAction(1);
        }
        if (this.f351472c != null) {
            menu.add(0, 1, 1, R.string.paste).setShowAsAction(1);
        }
        if (this.f351473d != null) {
            menu.add(0, 2, 2, R.string.cut).setShowAsAction(1);
        }
        if (this.f351474e != null) {
            menu.add(0, 3, 3, R.string.selectAll).setShowAsAction(1);
        }
        return true;
    }
}
