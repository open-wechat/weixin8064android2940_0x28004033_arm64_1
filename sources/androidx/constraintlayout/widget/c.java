package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.appbrand.jsapi.share.h;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import gl.d4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes15.dex */
public class c {

    /* renamed from: b */
    public static final int[] f6657b = {0, 4, 8};

    /* renamed from: c */
    public static final SparseIntArray f6658c;

    /* renamed from: a */
    public final HashMap f6659a = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f6658c = sparseIntArray;
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintLeft_toLeftOf, 25);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintLeft_toRightOf, 26);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintRight_toLeftOf, 29);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintRight_toRightOf, 30);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintTop_toTopOf, 36);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintTop_toBottomOf, 35);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_editor_absoluteX, 6);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_editor_absoluteY, 7);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintGuide_begin, 17);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintGuide_end, 18);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintGuide_percent, 19);
        sparseIntArray.append(R$styleable.ConstraintSet_android_orientation, 27);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintStart_toEndOf, 32);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintStart_toStartOf, 33);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintEnd_toStartOf, 10);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintEnd_toEndOf, 9);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_goneMarginLeft, 13);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_goneMarginTop, 16);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_goneMarginRight, 14);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_goneMarginBottom, 11);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_goneMarginStart, 15);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_goneMarginEnd, 12);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintVertical_weight, 40);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHorizontal_weight, 39);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintVertical_chainStyle, 42);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHorizontal_bias, 20);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintVertical_bias, 37);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintDimensionRatio, 5);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintLeft_creator, 75);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintTop_creator, 75);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintRight_creator, 75);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintBottom_creator, 75);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintBaseline_creator, 75);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_marginLeft, 24);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_marginRight, 28);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_marginStart, 31);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_marginEnd, 8);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_marginTop, 34);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_marginBottom, 2);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_width, 23);
        sparseIntArray.append(R$styleable.ConstraintSet_android_layout_height, 21);
        sparseIntArray.append(R$styleable.ConstraintSet_android_visibility, 22);
        sparseIntArray.append(R$styleable.ConstraintSet_android_alpha, 43);
        sparseIntArray.append(R$styleable.ConstraintSet_android_elevation, 44);
        sparseIntArray.append(R$styleable.ConstraintSet_android_rotationX, 45);
        sparseIntArray.append(R$styleable.ConstraintSet_android_rotationY, 46);
        sparseIntArray.append(R$styleable.ConstraintSet_android_rotation, 60);
        sparseIntArray.append(R$styleable.ConstraintSet_android_scaleX, 47);
        sparseIntArray.append(R$styleable.ConstraintSet_android_scaleY, 48);
        sparseIntArray.append(R$styleable.ConstraintSet_android_transformPivotX, 49);
        sparseIntArray.append(R$styleable.ConstraintSet_android_transformPivotY, 50);
        sparseIntArray.append(R$styleable.ConstraintSet_android_translationX, 51);
        sparseIntArray.append(R$styleable.ConstraintSet_android_translationY, 52);
        sparseIntArray.append(R$styleable.ConstraintSet_android_translationZ, 53);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintWidth_default, 54);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHeight_default, 55);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintWidth_max, 56);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHeight_max, 57);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintWidth_min, 58);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHeight_min, 59);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintCircle, 61);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintCircleRadius, 62);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintCircleAngle, 63);
        sparseIntArray.append(R$styleable.ConstraintSet_android_id, 38);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintWidth_percent, 69);
        sparseIntArray.append(R$styleable.ConstraintSet_layout_constraintHeight_percent, 70);
        sparseIntArray.append(R$styleable.ConstraintSet_chainUseRtl, 71);
        sparseIntArray.append(R$styleable.ConstraintSet_barrierDirection, 72);
        sparseIntArray.append(R$styleable.ConstraintSet_constraint_referenced_ids, 73);
        sparseIntArray.append(R$styleable.ConstraintSet_barrierAllowsGoneWidgets, 74);
    }

    public static int j(TypedArray typedArray, int i16, int i17) {
        int resourceId = typedArray.getResourceId(i16, i17);
        return resourceId == -1 ? typedArray.getInt(i16, -1) : resourceId;
    }

    public void a(ConstraintLayout constraintLayout) {
        int i16;
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.f6659a;
        HashSet hashSet = new HashSet(map.keySet());
        int i17 = 0;
        while (i17 < childCount) {
            View childAt = constraintLayout.getChildAt(i17);
            int id6 = childAt.getId();
            if (id6 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (map.containsKey(Integer.valueOf(id6))) {
                hashSet.remove(Integer.valueOf(id6));
                b bVar = (b) map.get(Integer.valueOf(id6));
                if (childAt instanceof Barrier) {
                    bVar.f6648t0 = 1;
                }
                int i18 = bVar.f6648t0;
                if (i18 != -1 && i18 == 1) {
                    Barrier barrier = (Barrier) childAt;
                    barrier.setId(id6);
                    barrier.setType(bVar.f6646s0);
                    barrier.setAllowsGoneWidget(bVar.f6644r0);
                    int[] iArr = bVar.f6650u0;
                    if (iArr != null) {
                        barrier.setReferencedIds(iArr);
                    } else {
                        String str = bVar.f6652v0;
                        if (str != null) {
                            int[] iArrF = f(barrier, str);
                            bVar.f6650u0 = iArrF;
                            barrier.setReferencedIds(iArrF);
                        }
                    }
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
                bVar.a(layoutParams);
                childAt.setLayoutParams(layoutParams);
                int i19 = bVar.f6608J;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i19));
                Collections.reverse(arrayList);
                ie0.a.d(childAt, arrayList.toArray(), "androidx/constraintlayout/widget/ConstraintSet", "applyToInternal", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(childAt, "androidx/constraintlayout/widget/ConstraintSet", "applyToInternal", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                float f16 = bVar.U;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(f16));
                Collections.reverse(arrayList2);
                i16 = childCount;
                ie0.a.d(childAt, arrayList2.toArray(), "androidx/constraintlayout/widget/ConstraintSet", "applyToInternal", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(childAt, "androidx/constraintlayout/widget/ConstraintSet", "applyToInternal", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                childAt.setRotation(bVar.X);
                childAt.setRotationX(bVar.Y);
                childAt.setRotationY(bVar.Z);
                childAt.setScaleX(bVar.f6610a0);
                childAt.setScaleY(bVar.f6612b0);
                if (!Float.isNaN(bVar.f6614c0)) {
                    childAt.setPivotX(bVar.f6614c0);
                }
                if (!Float.isNaN(bVar.f6616d0)) {
                    childAt.setPivotY(bVar.f6616d0);
                }
                childAt.setTranslationX(bVar.f6618e0);
                childAt.setTranslationY(bVar.f6620f0);
                childAt.setTranslationZ(bVar.f6622g0);
                if (bVar.V) {
                    childAt.setElevation(bVar.W);
                }
            } else {
                i16 = childCount;
            }
            i17++;
            childCount = i16;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            b bVar2 = (b) map.get(num);
            int i26 = bVar2.f6648t0;
            if (i26 != -1 && i26 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = bVar2.f6650u0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = bVar2.f6652v0;
                    if (str2 != null) {
                        int[] iArrF2 = f(barrier2, str2);
                        bVar2.f6650u0 = iArrF2;
                        barrier2.setReferencedIds(iArrF2);
                    }
                }
                barrier2.setType(bVar2.f6646s0);
                ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                barrier2.e();
                bVar2.a(layoutParams2);
                constraintLayout.addView(barrier2, layoutParams2);
            }
            if (bVar2.f6609a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
                bVar2.a(layoutParams3);
                constraintLayout.addView(guideline, layoutParams3);
            }
        }
    }

    public void b(int i16, int i17) {
        HashMap map = this.f6659a;
        if (map.containsKey(Integer.valueOf(i16))) {
            b bVar = (b) map.get(Integer.valueOf(i16));
            switch (i17) {
                case 1:
                    bVar.f6625i = -1;
                    bVar.f6623h = -1;
                    bVar.D = -1;
                    bVar.K = -1;
                    return;
                case 2:
                    bVar.f6629k = -1;
                    bVar.f6627j = -1;
                    bVar.E = -1;
                    bVar.M = -1;
                    return;
                case 3:
                    bVar.f6633m = -1;
                    bVar.f6631l = -1;
                    bVar.F = -1;
                    bVar.L = -1;
                    return;
                case 4:
                    bVar.f6635n = -1;
                    bVar.f6637o = -1;
                    bVar.G = -1;
                    bVar.N = -1;
                    return;
                case 5:
                    bVar.f6639p = -1;
                    return;
                case 6:
                    bVar.f6641q = -1;
                    bVar.f6643r = -1;
                    bVar.I = -1;
                    bVar.P = -1;
                    return;
                case 7:
                    bVar.f6645s = -1;
                    bVar.f6647t = -1;
                    bVar.H = -1;
                    bVar.O = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.f6659a;
        map.clear();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = constraintLayout.getChildAt(i16);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt.getLayoutParams();
            int id6 = childAt.getId();
            if (id6 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map.containsKey(Integer.valueOf(id6))) {
                map.put(Integer.valueOf(id6), new b());
            }
            b bVar = (b) map.get(Integer.valueOf(id6));
            bVar.b(id6, layoutParams);
            bVar.f6608J = childAt.getVisibility();
            bVar.U = childAt.getAlpha();
            bVar.X = childAt.getRotation();
            bVar.Y = childAt.getRotationX();
            bVar.Z = childAt.getRotationY();
            bVar.f6610a0 = childAt.getScaleX();
            bVar.f6612b0 = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                bVar.f6614c0 = pivotX;
                bVar.f6616d0 = pivotY;
            }
            bVar.f6618e0 = childAt.getTranslationX();
            bVar.f6620f0 = childAt.getTranslationY();
            bVar.f6622g0 = childAt.getTranslationZ();
            if (bVar.V) {
                bVar.W = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                bVar.f6644r0 = barrier.f6532n.f316102m0;
                bVar.f6650u0 = barrier.getReferencedIds();
                bVar.f6646s0 = barrier.getType();
            }
        }
    }

    public void d(int i16, int i17, int i18, int i19) {
        HashMap map = this.f6659a;
        if (!map.containsKey(Integer.valueOf(i16))) {
            map.put(Integer.valueOf(i16), new b());
        }
        b bVar = (b) map.get(Integer.valueOf(i16));
        switch (i17) {
            case 1:
                if (i19 == 1) {
                    bVar.f6623h = i18;
                    bVar.f6625i = -1;
                    return;
                } else if (i19 == 2) {
                    bVar.f6625i = i18;
                    bVar.f6623h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + l(i19) + " undefined");
                }
            case 2:
                if (i19 == 1) {
                    bVar.f6627j = i18;
                    bVar.f6629k = -1;
                    return;
                } else if (i19 == 2) {
                    bVar.f6629k = i18;
                    bVar.f6627j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
            case 3:
                if (i19 == 3) {
                    bVar.f6631l = i18;
                    bVar.f6633m = -1;
                    bVar.f6639p = -1;
                    return;
                } else if (i19 == 4) {
                    bVar.f6633m = i18;
                    bVar.f6631l = -1;
                    bVar.f6639p = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
            case 4:
                if (i19 == 4) {
                    bVar.f6637o = i18;
                    bVar.f6635n = -1;
                    bVar.f6639p = -1;
                    return;
                } else if (i19 == 3) {
                    bVar.f6635n = i18;
                    bVar.f6637o = -1;
                    bVar.f6639p = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
            case 5:
                if (i19 != 5) {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
                bVar.f6639p = i18;
                bVar.f6637o = -1;
                bVar.f6635n = -1;
                bVar.f6631l = -1;
                bVar.f6633m = -1;
                return;
            case 6:
                if (i19 == 6) {
                    bVar.f6643r = i18;
                    bVar.f6641q = -1;
                    return;
                } else if (i19 == 7) {
                    bVar.f6641q = i18;
                    bVar.f6643r = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
            case 7:
                if (i19 == 7) {
                    bVar.f6647t = i18;
                    bVar.f6645s = -1;
                    return;
                } else if (i19 == 6) {
                    bVar.f6645s = i18;
                    bVar.f6647t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
            default:
                throw new IllegalArgumentException(l(i17) + " to " + l(i19) + " unknown");
        }
    }

    public void e(int i16, int i17, int i18, int i19, int i26) {
        HashMap map = this.f6659a;
        if (!map.containsKey(Integer.valueOf(i16))) {
            map.put(Integer.valueOf(i16), new b());
        }
        b bVar = (b) map.get(Integer.valueOf(i16));
        switch (i17) {
            case 1:
                if (i19 == 1) {
                    bVar.f6623h = i18;
                    bVar.f6625i = -1;
                } else {
                    if (i19 != 2) {
                        throw new IllegalArgumentException("Left to " + l(i19) + " undefined");
                    }
                    bVar.f6625i = i18;
                    bVar.f6623h = -1;
                }
                bVar.D = i26;
                return;
            case 2:
                if (i19 == 1) {
                    bVar.f6627j = i18;
                    bVar.f6629k = -1;
                } else {
                    if (i19 != 2) {
                        throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                    }
                    bVar.f6629k = i18;
                    bVar.f6627j = -1;
                }
                bVar.E = i26;
                return;
            case 3:
                if (i19 == 3) {
                    bVar.f6631l = i18;
                    bVar.f6633m = -1;
                    bVar.f6639p = -1;
                } else {
                    if (i19 != 4) {
                        throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                    }
                    bVar.f6633m = i18;
                    bVar.f6631l = -1;
                    bVar.f6639p = -1;
                }
                bVar.F = i26;
                return;
            case 4:
                if (i19 == 4) {
                    bVar.f6637o = i18;
                    bVar.f6635n = -1;
                    bVar.f6639p = -1;
                } else {
                    if (i19 != 3) {
                        throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                    }
                    bVar.f6635n = i18;
                    bVar.f6637o = -1;
                    bVar.f6639p = -1;
                }
                bVar.G = i26;
                return;
            case 5:
                if (i19 != 5) {
                    throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                }
                bVar.f6639p = i18;
                bVar.f6637o = -1;
                bVar.f6635n = -1;
                bVar.f6631l = -1;
                bVar.f6633m = -1;
                return;
            case 6:
                if (i19 == 6) {
                    bVar.f6643r = i18;
                    bVar.f6641q = -1;
                } else {
                    if (i19 != 7) {
                        throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                    }
                    bVar.f6641q = i18;
                    bVar.f6643r = -1;
                }
                bVar.I = i26;
                return;
            case 7:
                if (i19 == 7) {
                    bVar.f6647t = i18;
                    bVar.f6645s = -1;
                } else {
                    if (i19 != 6) {
                        throw new IllegalArgumentException("right to " + l(i19) + " undefined");
                    }
                    bVar.f6645s = i18;
                    bVar.f6647t = -1;
                }
                bVar.H = i26;
                return;
            default:
                throw new IllegalArgumentException(l(i17) + " to " + l(i19) + " unknown");
        }
    }

    public final int[] f(View view, String str) throws IllegalAccessException, IllegalArgumentException {
        int iIntValue;
        HashMap map;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i16 = 0;
        int i17 = 0;
        while (i16 < strArrSplit.length) {
            String strTrim = strArrSplit[i16].trim();
            Object obj = null;
            try {
                iIntValue = R$id.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, d4.COL_ID, context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view.getParent();
                constraintLayout.getClass();
                if ((strTrim instanceof String) && (map = constraintLayout.f6550s) != null && map.containsKey(strTrim)) {
                    obj = constraintLayout.f6550s.get(strTrim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i17] = iIntValue;
            i16++;
            i17++;
        }
        return i17 != strArrSplit.length ? Arrays.copyOf(iArr, i17) : iArr;
    }

    public final b g(Context context, AttributeSet attributeSet) {
        b bVar = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ConstraintSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i16 = 0; i16 < indexCount; i16++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i16);
            SparseIntArray sparseIntArray = f6658c;
            int i17 = sparseIntArray.get(index);
            switch (i17) {
                case 1:
                    bVar.f6639p = j(typedArrayObtainStyledAttributes, index, bVar.f6639p);
                    break;
                case 2:
                    bVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.G);
                    break;
                case 3:
                    bVar.f6637o = j(typedArrayObtainStyledAttributes, index, bVar.f6637o);
                    break;
                case 4:
                    bVar.f6635n = j(typedArrayObtainStyledAttributes, index, bVar.f6635n);
                    break;
                case 5:
                    bVar.f6653w = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    bVar.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.A);
                    break;
                case 7:
                    bVar.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.B);
                    break;
                case 8:
                    bVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.H);
                    break;
                case 9:
                    bVar.f6647t = j(typedArrayObtainStyledAttributes, index, bVar.f6647t);
                    break;
                case 10:
                    bVar.f6645s = j(typedArrayObtainStyledAttributes, index, bVar.f6645s);
                    break;
                case 11:
                    bVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.N);
                    break;
                case 12:
                    bVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.O);
                    break;
                case 13:
                    bVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.K);
                    break;
                case 14:
                    bVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.M);
                    break;
                case 15:
                    bVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.P);
                    break;
                case 16:
                    bVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.L);
                    break;
                case 17:
                    bVar.f6617e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f6617e);
                    break;
                case 18:
                    bVar.f6619f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, bVar.f6619f);
                    break;
                case 19:
                    bVar.f6621g = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6621g);
                    break;
                case 20:
                    bVar.f6649u = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6649u);
                    break;
                case 21:
                    bVar.f6613c = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f6613c);
                    break;
                case 22:
                    bVar.f6608J = f6657b[typedArrayObtainStyledAttributes.getInt(index, bVar.f6608J)];
                    break;
                case 23:
                    bVar.f6611b = typedArrayObtainStyledAttributes.getLayoutDimension(index, bVar.f6611b);
                    break;
                case 24:
                    bVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.D);
                    break;
                case 25:
                    bVar.f6623h = j(typedArrayObtainStyledAttributes, index, bVar.f6623h);
                    break;
                case 26:
                    bVar.f6625i = j(typedArrayObtainStyledAttributes, index, bVar.f6625i);
                    break;
                case 27:
                    bVar.C = typedArrayObtainStyledAttributes.getInt(index, bVar.C);
                    break;
                case 28:
                    bVar.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.E);
                    break;
                case 29:
                    bVar.f6627j = j(typedArrayObtainStyledAttributes, index, bVar.f6627j);
                    break;
                case 30:
                    bVar.f6629k = j(typedArrayObtainStyledAttributes, index, bVar.f6629k);
                    break;
                case 31:
                    bVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.I);
                    break;
                case 32:
                    bVar.f6641q = j(typedArrayObtainStyledAttributes, index, bVar.f6641q);
                    break;
                case 33:
                    bVar.f6643r = j(typedArrayObtainStyledAttributes, index, bVar.f6643r);
                    break;
                case 34:
                    bVar.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.F);
                    break;
                case 35:
                    bVar.f6633m = j(typedArrayObtainStyledAttributes, index, bVar.f6633m);
                    break;
                case 36:
                    bVar.f6631l = j(typedArrayObtainStyledAttributes, index, bVar.f6631l);
                    break;
                case 37:
                    bVar.f6651v = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6651v);
                    break;
                case 38:
                    bVar.f6615d = typedArrayObtainStyledAttributes.getResourceId(index, bVar.f6615d);
                    break;
                case 39:
                    bVar.R = typedArrayObtainStyledAttributes.getFloat(index, bVar.R);
                    break;
                case 40:
                    bVar.Q = typedArrayObtainStyledAttributes.getFloat(index, bVar.Q);
                    break;
                case 41:
                    bVar.S = typedArrayObtainStyledAttributes.getInt(index, bVar.S);
                    break;
                case 42:
                    bVar.T = typedArrayObtainStyledAttributes.getInt(index, bVar.T);
                    break;
                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                    bVar.U = typedArrayObtainStyledAttributes.getFloat(index, bVar.U);
                    break;
                case 44:
                    bVar.V = true;
                    bVar.W = typedArrayObtainStyledAttributes.getDimension(index, bVar.W);
                    break;
                case 45:
                    bVar.Y = typedArrayObtainStyledAttributes.getFloat(index, bVar.Y);
                    break;
                case 46:
                    bVar.Z = typedArrayObtainStyledAttributes.getFloat(index, bVar.Z);
                    break;
                case 47:
                    bVar.f6610a0 = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6610a0);
                    break;
                case 48:
                    bVar.f6612b0 = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6612b0);
                    break;
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                    bVar.f6614c0 = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6614c0);
                    break;
                case 50:
                    bVar.f6616d0 = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6616d0);
                    break;
                case 51:
                    bVar.f6618e0 = typedArrayObtainStyledAttributes.getDimension(index, bVar.f6618e0);
                    break;
                case 52:
                    bVar.f6620f0 = typedArrayObtainStyledAttributes.getDimension(index, bVar.f6620f0);
                    break;
                case 53:
                    bVar.f6622g0 = typedArrayObtainStyledAttributes.getDimension(index, bVar.f6622g0);
                    break;
                default:
                    switch (i17) {
                        case 60:
                            bVar.X = typedArrayObtainStyledAttributes.getFloat(index, bVar.X);
                            break;
                        case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                            bVar.f6654x = j(typedArrayObtainStyledAttributes, index, bVar.f6654x);
                            break;
                        case 62:
                            bVar.f6655y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, bVar.f6655y);
                            break;
                        case 63:
                            bVar.f6656z = typedArrayObtainStyledAttributes.getFloat(index, bVar.f6656z);
                            break;
                        default:
                            switch (i17) {
                                case 69:
                                    bVar.f6640p0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 70:
                                    bVar.f6642q0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    break;
                                case 72:
                                    bVar.f6646s0 = typedArrayObtainStyledAttributes.getInt(index, bVar.f6646s0);
                                    break;
                                case h.CTRL_INDEX /* 73 */:
                                    bVar.f6652v0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 74:
                                    bVar.f6644r0 = typedArrayObtainStyledAttributes.getBoolean(index, bVar.f6644r0);
                                    break;
                                case 75:
                                    Integer.toHexString(index);
                                    sparseIntArray.get(index);
                                    break;
                                default:
                                    Integer.toHexString(index);
                                    sparseIntArray.get(index);
                                    break;
                            }
                    }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return bVar;
    }

    public final b h(int i16) {
        HashMap map = this.f6659a;
        if (!map.containsKey(Integer.valueOf(i16))) {
            map.put(Integer.valueOf(i16), new b());
        }
        return (b) map.get(Integer.valueOf(i16));
    }

    public void i(Context context, int i16) {
        XmlResourceParser xml = context.getResources().getXml(i16);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    b bVarG = g(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        bVarG.f6609a = true;
                    }
                    this.f6659a.put(Integer.valueOf(bVarG.f6615d), bVarG);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public void k(int i16, int i17) {
        h(i16).S = i17;
    }

    public final String l(int i16) {
        switch (i16) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }
}
