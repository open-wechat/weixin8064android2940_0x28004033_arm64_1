package s72;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import wq4.an0;
import wq4.cu2;

/* loaded from: classes2.dex */
public final class t2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n3 f353331d;

    public t2(n3 n3Var) {
        this.f353331d = n3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v9, types: [kotlinx.coroutines.q2] */
    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean z16;
        cu2 cu2Var;
        View view;
        Continuation continuation2;
        View view2;
        n5.j0 j0Var;
        int i16;
        kotlinx.coroutines.x0 x0Var;
        FinderItem feedObject;
        qd2.t tVar = (qd2.t) obj;
        n3 n3Var = this.f353331d;
        if (tVar != null && ((z16 = tVar instanceof qd2.m0))) {
            n3Var.getClass();
            qd2.m0 m0Var = z16 ? (qd2.m0) tVar : null;
            if (m0Var != null && (cu2Var = m0Var.f335606v) != null) {
                u42.g gVar = n3Var.f369882d;
                BaseFinderFeed baseFinderFeed = gVar.f369889h;
                FinderObject finderObject = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null) ? null : feedObject.getFinderObject();
                an0 an0VarD = finderObject != null ? FinderItem.Companion.d(finderObject) : null;
                n3Var.f353161s = String.valueOf(cu2Var.getLong(0));
                if (n3Var.f353164v) {
                    kotlinx.coroutines.x0 x0Var2 = gVar.f369888g;
                    if (x0Var2 != null) {
                        kotlinx.coroutines.l.d(x0Var2, null, null, new m3(n3Var, an0VarD, cu2Var, null), 3, null);
                    }
                } else {
                    boolean z17 = n3Var.f353165w;
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    if (z17) {
                        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "renderExp2Layout", null);
                        c75.s0 s0Var = gVar.f369890i;
                        Context context = s0Var != null ? s0Var.f20431e : null;
                        if (context != null && s0Var != null && (view2 = s0Var.itemView) != null) {
                            ViewGroup viewGroup = n3Var.f353151f;
                            MMNeat7extView mMNeat7extView = viewGroup != null ? (MMNeat7extView) viewGroup.findViewById(R.id.djp) : null;
                            if (mMNeat7extView != null) {
                                mMNeat7extView.setMaxLines(1);
                            }
                            ViewGroup viewGroup2 = n3Var.f353152g;
                            ViewGroup viewGroup3 = viewGroup2 != null ? (ViewGroup) viewGroup2.findViewById(R.id.mad) : null;
                            View viewInflate = LayoutInflater.from(context).inflate(R.layout.aqt, viewGroup3, false);
                            kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup4 = (ViewGroup) viewInflate;
                            if (viewGroup3 != null) {
                                viewGroup3.removeAllViews();
                            }
                            n5.j0 j0Var2 = viewGroup3 != null ? new n5.j0(viewGroup3, viewGroup4) : null;
                            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.aqu, viewGroup3, false);
                            kotlin.jvm.internal.o.e(viewInflate2, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup5 = (ViewGroup) viewInflate2;
                            n5.j0 j0Var3 = viewGroup3 != null ? new n5.j0(viewGroup3, viewGroup5) : null;
                            TextView textView = (TextView) viewGroup5.findViewById(R.id.l6g);
                            kotlin.jvm.internal.o.d(textView);
                            sj.a(textView);
                            if (!(viewGroup3 != null && viewGroup3.getVisibility() == 0) && viewGroup3 != null) {
                                viewGroup3.setVisibility(0);
                            }
                            s65.a1.h(viewGroup4, new z2(n3Var, an0VarD));
                            s65.a1.h(viewGroup5, new a3(n3Var));
                            FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewGroup4.findViewById(R.id.lcc);
                            n3Var.f353154i = finderLiveOnliveWidget;
                            if (finderLiveOnliveWidget != null) {
                                finderLiveOnliveWidget.c();
                            }
                            ImageView imageView = (ImageView) viewGroup4.findViewById(R.id.l78);
                            if (imageView != null) {
                                fj0.d dVarE = p1Var.e();
                                v52.d5 d5Var = (v52.d5) bv4.n0.c(v52.d5.class);
                                LinkedList list = cu2Var.getList(2);
                                kotlin.jvm.internal.o.f(list, "getImg_urls(...)");
                                String str = (String) ph5.n0.X(list);
                                if (str == null) {
                                    str = "";
                                }
                                j0Var = j0Var3;
                                dVarE.c(((dz0.p7) d5Var).aa(str, f40.f119622f), imageView, p1Var.h(oe2.o1.f319037s));
                                i16 = R.id.l78;
                            } else {
                                j0Var = j0Var3;
                                i16 = R.id.l78;
                            }
                            ImageView imageView2 = (ImageView) viewGroup5.findViewById(i16);
                            if (imageView2 != null) {
                                fj0.d dVarE2 = p1Var.e();
                                v52.d5 d5Var2 = (v52.d5) bv4.n0.c(v52.d5.class);
                                LinkedList list2 = cu2Var.getList(2);
                                kotlin.jvm.internal.o.f(list2, "getImg_urls(...)");
                                String str2 = (String) ph5.n0.X(list2);
                                if (str2 == null) {
                                    str2 = "";
                                }
                                dVarE2.c(((dz0.p7) d5Var2).aa(str2, f40.f119622f), imageView2, p1Var.h(oe2.o1.f319037s));
                            }
                            TextView textView2 = (TextView) viewGroup5.findViewById(R.id.l7s);
                            if (textView2 != null) {
                                textView2.setText(cu2Var.getString(1));
                            }
                            TextView textView3 = (TextView) viewGroup5.findViewById(R.id.l7i);
                            if (textView3 != null) {
                                j42.n.b(textView3, false);
                            }
                            if (textView3 != null) {
                                textView3.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(cu2Var.getInteger(4))));
                            }
                            viewGroup4.setOnClickListener(new b3(cu2Var, n3Var, view2));
                            viewGroup5.setOnClickListener(new c3(cu2Var, n3Var, view2));
                            textView.setOnClickListener(new d3(cu2Var, n3Var, view2));
                            kotlinx.coroutines.q2 q2Var = n3Var.f353163u;
                            if (q2Var != null) {
                                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                            }
                            c75.s0 s0Var2 = gVar.f369890i;
                            n3Var.f353163u = (s0Var2 == null || (x0Var = s0Var2.f20430d) == null) ? null : kotlinx.coroutines.l.d(x0Var, null, null, new e3(an0VarD, viewGroup4, j0Var2, viewGroup5, n3Var, j0Var, null), 3, null);
                        }
                    } else if (n3Var.f353166x) {
                        com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "renderExp5Layout", null);
                        if (n3Var.f353168z) {
                            com.tencent.mm.sdk.platformtools.m2.j("LiveConvertShoppingPromoteController", "productDismissed return", null);
                        } else {
                            c75.s0 s0Var3 = gVar.f369890i;
                            Context context2 = s0Var3 != null ? s0Var3.f20431e : null;
                            if (context2 != null && s0Var3 != null && (view = s0Var3.itemView) != null) {
                                ViewGroup viewGroup6 = (ViewGroup) view.findViewById(R.id.q4u);
                                ImageView imageView3 = viewGroup6 != null ? (ImageView) viewGroup6.findViewById(R.id.l78) : null;
                                if (imageView3 != null) {
                                    fj0.d dVarE3 = p1Var.e();
                                    v52.d5 d5Var3 = (v52.d5) bv4.n0.c(v52.d5.class);
                                    LinkedList list3 = cu2Var.getList(2);
                                    kotlin.jvm.internal.o.f(list3, "getImg_urls(...)");
                                    String str3 = (String) ph5.n0.X(list3);
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    dVarE3.c(((dz0.p7) d5Var3).aa(str3, f40.f119622f), imageView3, p1Var.h(oe2.o1.f319037s));
                                }
                                TextView textView4 = (TextView) viewGroup6.findViewById(R.id.l7s);
                                if (textView4 != null) {
                                    textView4.setText(cu2Var.getString(1));
                                }
                                TextView textView5 = (TextView) viewGroup6.findViewById(R.id.l7i);
                                if (textView5 != null) {
                                    j42.n.b(textView5, false);
                                }
                                TextView textView6 = (TextView) viewGroup6.findViewById(R.id.q_9);
                                if (textView6 != null) {
                                    textView6.setVisibility(0);
                                }
                                if (textView6 != null) {
                                    textView6.setText(context2.getString(R.string.een));
                                }
                                if (textView5 != null) {
                                    textView5.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(cu2Var.getInteger(4))));
                                }
                                s65.a1.h(viewGroup6, new f3(n3Var, an0VarD));
                                viewGroup6.setOnClickListener(new g3(cu2Var, n3Var, view));
                                kotlinx.coroutines.q2 q2Var2 = n3Var.f353163u;
                                if (q2Var2 != null) {
                                    continuation2 = null;
                                    kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
                                } else {
                                    continuation2 = null;
                                }
                                c75.s0 s0Var4 = gVar.f369890i;
                                ?? D = continuation2;
                                if (s0Var4 != null) {
                                    kotlinx.coroutines.x0 x0Var3 = s0Var4.f20430d;
                                    D = continuation2;
                                    if (x0Var3 != null) {
                                        D = kotlinx.coroutines.l.d(x0Var3, null, null, new i3(n3Var, an0VarD, viewGroup6, continuation2), 3, null);
                                    }
                                }
                                n3Var.f353163u = D;
                            }
                        }
                    }
                }
            }
        } else if (n3Var.f353164v) {
            ViewGroup viewGroup7 = n3Var.f353155m;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(8);
            }
        } else if (n3Var.f353165w) {
            ViewGroup viewGroup8 = n3Var.f353150e;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
            }
        } else if (n3Var.f353166x) {
            ViewGroup viewGroup9 = n3Var.f353153h;
            View viewFindViewById = viewGroup9 != null ? viewGroup9.findViewById(R.id.q4u) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view3 = viewFindViewById;
                ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController", "hideShoppingBubbleArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveConvertShoppingPromoteController", "hideShoppingBubbleArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
