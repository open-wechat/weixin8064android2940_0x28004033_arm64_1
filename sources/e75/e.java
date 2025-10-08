package e75;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.s2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class e implements s2 {
    public static final b E = new b(null);
    public boolean A;
    public int B;
    public boolean C;
    public c D;

    /* renamed from: d, reason: collision with root package name */
    public final a f219576d;

    /* renamed from: g, reason: collision with root package name */
    public int f219579g;

    /* renamed from: h, reason: collision with root package name */
    public int f219580h;

    /* renamed from: i, reason: collision with root package name */
    public int f219581i;

    /* renamed from: m, reason: collision with root package name */
    public final int f219582m;

    /* renamed from: o, reason: collision with root package name */
    public RecyclerView f219584o;

    /* renamed from: q, reason: collision with root package name */
    public int f219586q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f219587r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f219588s;

    /* renamed from: t, reason: collision with root package name */
    public int f219589t;

    /* renamed from: u, reason: collision with root package name */
    public int f219590u;

    /* renamed from: v, reason: collision with root package name */
    public int f219591v;

    /* renamed from: w, reason: collision with root package name */
    public int f219592w;

    /* renamed from: x, reason: collision with root package name */
    public int f219593x;

    /* renamed from: y, reason: collision with root package name */
    public int f219594y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f219595z;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f219577e = new Handler();

    /* renamed from: f, reason: collision with root package name */
    public final d f219578f = new d(this);

    /* renamed from: n, reason: collision with root package name */
    public final i f219583n = i.f219598d;

    /* renamed from: p, reason: collision with root package name */
    public int f219585p = -1;

    static {
        m2.k();
    }

    public e(Context context, a aVar, kotlin.jvm.internal.i iVar) {
        this.f219576d = aVar;
        this.f219579g = context.getResources().getDimensionPixelSize(R.dimen.f36689hr);
        this.f219582m = (int) ((((int) (context.getResources().getDimensionPixelSize(R.dimen.f36684hm) * 2.5d)) / 1000) * 25);
    }

    @Override // androidx.recyclerview.widget.s2
    public void a(RecyclerView view, MotionEvent event) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(event);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/dragselect/DragSelectTouchListener", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", this, array);
        o.g(view, "view");
        o.g(event, "event");
        if (this.f219588s) {
            ie0.a.h(this, "com/tencent/mm/view/recyclerview/dragselect/DragSelectTouchListener", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
            return;
        }
        int action = event.getAction();
        Rect rect = f.f219596a;
        int iA = f.a(view, event.getX(), event.getY());
        float y16 = event.getY();
        if (action == 1) {
            d();
            ie0.a.h(this, "com/tencent/mm/view/recyclerview/dragselect/DragSelectTouchListener", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
            return;
        }
        if (action == 2) {
            if (this.f219579g > -1) {
                float f16 = this.f219591v;
                Handler handler = this.f219577e;
                int i16 = this.f219582m;
                d dVar = this.f219578f;
                if (y16 >= f16 && y16 <= this.f219592w) {
                    this.A = false;
                    if (!this.f219595z) {
                        this.f219595z = true;
                        handler.removeCallbacks(dVar);
                        handler.postDelayed(dVar, 25L);
                        if (!this.C) {
                            this.C = true;
                        }
                    }
                    this.B = i16;
                } else if (y16 >= this.f219593x && y16 <= this.f219594y) {
                    this.f219595z = false;
                    if (!this.A) {
                        this.A = true;
                        handler.removeCallbacks(dVar);
                        handler.postDelayed(dVar, 25L);
                        if (!this.C) {
                            this.C = true;
                        }
                    }
                    this.B = i16;
                } else if (this.f219595z || this.A) {
                    handler.removeCallbacks(dVar);
                    if (this.C) {
                        this.C = false;
                    }
                    this.f219595z = false;
                    this.A = false;
                }
            }
            e(iA);
            if (iA != -1) {
                c cVar = this.D;
                if (cVar != null) {
                    cVar.f219573a = event.getX();
                    cVar.f219574b = event.getY();
                } else {
                    cVar = new c(event);
                }
                this.D = cVar;
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/recyclerview/dragselect/DragSelectTouchListener", "androidx/recyclerview/widget/RecyclerView$OnItemTouchListener", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V");
    }

    @Override // androidx.recyclerview.widget.s2
    public boolean b(RecyclerView view, MotionEvent event) {
        o.g(view, "view");
        o.g(event, "event");
        this.f219588s = false;
        c2 adapter = view.getAdapter();
        boolean z16 = this.f219587r && !((adapter != null ? adapter.getItemCount() : 0) == 0);
        if (z16) {
            this.f219584o = view;
            view.getMeasuredHeight();
            int i16 = this.f219579g;
            if (i16 > -1) {
                this.f219591v = 0;
                this.f219592w = i16 + 0;
                this.f219593x = (view.getMeasuredHeight() - this.f219579g) - 0;
                int measuredHeight = view.getMeasuredHeight() - 0;
                this.f219594y = measuredHeight;
                int i17 = this.f219580h;
                if (i17 != 0) {
                    this.f219591v += i17;
                }
                int i18 = this.f219581i;
                if (i18 != 0) {
                    this.f219594y = measuredHeight + i18;
                }
            }
        }
        if (z16 && event.getAction() == 1) {
            d();
        }
        return z16;
    }

    @Override // androidx.recyclerview.widget.s2
    public void c(boolean z16) {
    }

    public final void d() {
        this.f219587r = false;
        this.f219595z = false;
        this.A = false;
        this.f219577e.removeCallbacks(this.f219578f);
        if (this.C) {
            this.C = false;
        }
        this.D = null;
    }

    public final void e(int i16) {
        int i17;
        int i18;
        System.currentTimeMillis();
        i iVar = i.f219599e;
        a aVar = this.f219576d;
        i iVar2 = this.f219583n;
        if (iVar2 == iVar && i16 != -1) {
            if (this.f219585p == i16) {
                return;
            }
            this.f219585p = i16;
            aVar.a(i16, !aVar.c(i16));
            return;
        }
        if (iVar2 != i.f219598d || i16 == -1 || this.f219585p == i16) {
            return;
        }
        this.f219585p = i16;
        if (this.f219589t == -1) {
            this.f219589t = i16;
        }
        if (this.f219590u == -1) {
            this.f219590u = i16;
        }
        if (i16 > this.f219590u) {
            this.f219590u = i16;
        }
        if (i16 < this.f219589t) {
            this.f219589t = i16;
        }
        int i19 = this.f219586q;
        int i26 = this.f219589t;
        int i27 = this.f219590u;
        if (i19 == i16) {
            if (i26 <= i27) {
                while (true) {
                    if (i26 != i19) {
                        aVar.a(i26, false);
                    }
                    if (i26 == i27) {
                        break;
                    } else {
                        i26++;
                    }
                }
            }
        } else if (i16 < i19) {
            if (i16 <= i19) {
                int i28 = i19;
                while (true) {
                    aVar.a(i28, true);
                    if (i28 == i16) {
                        break;
                    } else {
                        i28--;
                    }
                }
            }
            if (i26 > -1 && i26 < i16) {
                while (i26 < i16) {
                    if (i26 != i19) {
                        aVar.a(i26, false);
                    }
                    i26++;
                }
            }
            if (i27 > -1 && (i18 = i19 + 1) <= i27) {
                while (true) {
                    aVar.a(i18, false);
                    if (i18 == i27) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
        } else {
            if (i19 <= i16) {
                int i29 = i19;
                while (true) {
                    aVar.a(i29, true);
                    if (i29 == i16) {
                        break;
                    } else {
                        i29++;
                    }
                }
            }
            if (i27 > -1 && i27 > i16 && (i17 = i16 + 1) <= i27) {
                while (true) {
                    if (i17 != i19) {
                        aVar.a(i17, false);
                    }
                    if (i17 == i27) {
                        break;
                    } else {
                        i17++;
                    }
                }
            }
            if (i26 > -1) {
                while (i26 < i19) {
                    aVar.a(i26, false);
                    i26++;
                }
            }
        }
        int i36 = this.f219586q;
        int i37 = this.f219585p;
        if (i36 == i37) {
            this.f219589t = i37;
            this.f219590u = i37;
        }
    }

    public final boolean f(boolean z16, int i16) {
        if (z16 && this.f219587r) {
            return false;
        }
        this.f219585p = -1;
        this.f219589t = -1;
        this.f219590u = -1;
        this.f219577e.removeCallbacks(this.f219578f);
        if (this.C) {
            this.C = false;
        }
        this.f219595z = false;
        this.A = false;
        if (!z16) {
            this.f219586q = -1;
            return false;
        }
        a aVar = this.f219576d;
        if (!aVar.b(i16)) {
            this.f219587r = false;
            this.f219586q = -1;
            return false;
        }
        aVar.a(i16, true);
        this.f219587r = z16;
        this.f219586q = i16;
        this.f219585p = i16;
        return true;
    }
}
