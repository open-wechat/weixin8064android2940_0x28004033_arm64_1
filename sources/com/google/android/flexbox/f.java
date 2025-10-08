package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import g4.y;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final a f25881a;

    /* renamed from: b, reason: collision with root package name */
    public boolean[] f25882b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f25883c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f25884d;

    /* renamed from: e, reason: collision with root package name */
    public long[] f25885e;

    public f(a aVar) {
        this.f25881a = aVar;
    }

    public final void a(List list, b bVar, int i16, int i17) {
        bVar.f25871m = i17;
        this.f25881a.j(bVar);
        bVar.f25874p = i16;
        list.add(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.google.android.flexbox.d r29, int r30, int r31, int r32, int r33, int r34, java.util.List r35) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.f.b(com.google.android.flexbox.d, int, int, int, int, int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.getMinWidth()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.getMinWidth()
        L19:
            r3 = r4
            goto L27
        L1b:
            int r3 = r0.getMaxWidth()
            if (r1 <= r3) goto L26
            int r1 = r0.getMaxWidth()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.getMinHeight()
            if (r2 >= r5) goto L32
            int r2 = r0.getMinHeight()
            goto L3e
        L32:
            int r5 = r0.getMaxHeight()
            if (r2 <= r5) goto L3d
            int r2 = r0.getMaxHeight()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.v(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f25881a
            r0.k(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.f.c(android.view.View, int):void");
    }

    public void d(List list, int i16) {
        int i17 = this.f25883c[i16];
        if (i17 == -1) {
            i17 = 0;
        }
        if (list.size() > i17) {
            list.subList(i17, list.size()).clear();
        }
        int[] iArr = this.f25883c;
        int length = iArr.length - 1;
        if (i16 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i16, length, -1);
        }
        long[] jArr = this.f25884d;
        int length2 = jArr.length - 1;
        if (i16 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i16, length2, 0L);
        }
    }

    public final List e(List list, int i16, int i17) {
        int i18 = (i16 - i17) / 2;
        ArrayList arrayList = new ArrayList();
        b bVar = new b();
        bVar.f25865g = i18;
        int size = list.size();
        for (int i19 = 0; i19 < size; i19++) {
            if (i19 == 0) {
                arrayList.add(bVar);
            }
            arrayList.add((b) list.get(i19));
            if (i19 == list.size() - 1) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final List f(int i16) {
        ArrayList arrayList = new ArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            FlexItem flexItem = (FlexItem) this.f25881a.c(i17).getLayoutParams();
            e eVar = new e(null);
            eVar.f25880e = flexItem.getOrder();
            eVar.f25879d = i17;
            arrayList.add(eVar);
        }
        return arrayList;
    }

    public void g(int i16, int i17, int i18) {
        int mode;
        int size;
        a aVar = this.f25881a;
        int flexDirection = aVar.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            mode = View.MeasureSpec.getMode(i17);
            size = View.MeasureSpec.getSize(i17);
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i16);
            size = View.MeasureSpec.getSize(i16);
        }
        List<b> flexLinesInternal = aVar.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = aVar.getSumOfCrossSize() + i18;
            int i19 = 0;
            if (flexLinesInternal.size() == 1) {
                ((b) flexLinesInternal.get(0)).f25865g = size - i18;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = aVar.getAlignContent();
                if (alignContent == 1) {
                    b bVar = new b();
                    bVar.f25865g = size - sumOfCrossSize;
                    flexLinesInternal.add(0, bVar);
                    return;
                }
                if (alignContent == 2) {
                    aVar.setFlexLines(e(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size2 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size3 = flexLinesInternal.size();
                    float f16 = 0.0f;
                    while (i19 < size3) {
                        arrayList.add((b) flexLinesInternal.get(i19));
                        if (i19 != flexLinesInternal.size() - 1) {
                            b bVar2 = new b();
                            if (i19 == flexLinesInternal.size() - 2) {
                                bVar2.f25865g = Math.round(f16 + size2);
                                f16 = 0.0f;
                            } else {
                                bVar2.f25865g = Math.round(size2);
                            }
                            int i26 = bVar2.f25865g;
                            f16 += size2 - i26;
                            if (f16 > 1.0f) {
                                bVar2.f25865g = i26 + 1;
                                f16 -= 1.0f;
                            } else if (f16 < -1.0f) {
                                bVar2.f25865g = i26 - 1;
                                f16 += 1.0f;
                            }
                            arrayList.add(bVar2);
                        }
                        i19++;
                    }
                    aVar.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        aVar.setFlexLines(e(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size4 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    b bVar3 = new b();
                    bVar3.f25865g = size4;
                    for (b bVar4 : flexLinesInternal) {
                        arrayList2.add(bVar3);
                        arrayList2.add(bVar4);
                        arrayList2.add(bVar3);
                    }
                    aVar.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size5 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size6 = flexLinesInternal.size();
                    float f17 = 0.0f;
                    while (i19 < size6) {
                        b bVar5 = (b) flexLinesInternal.get(i19);
                        float f18 = bVar5.f25865g + size5;
                        if (i19 == flexLinesInternal.size() - 1) {
                            f18 += f17;
                            f17 = 0.0f;
                        }
                        int iRound = Math.round(f18);
                        f17 += f18 - iRound;
                        if (f17 > 1.0f) {
                            iRound++;
                            f17 -= 1.0f;
                        } else if (f17 < -1.0f) {
                            iRound--;
                            f17 += 1.0f;
                        }
                        bVar5.f25865g = iRound;
                        i19++;
                    }
                }
            }
        }
    }

    public void h(int i16, int i17, int i18) {
        int size;
        int paddingLeft;
        int paddingRight;
        a aVar = this.f25881a;
        int flexItemCount = aVar.getFlexItemCount();
        boolean[] zArr = this.f25882b;
        if (zArr == null) {
            this.f25882b = new boolean[Math.max(flexItemCount, 10)];
        } else if (zArr.length < flexItemCount) {
            this.f25882b = new boolean[Math.max(zArr.length * 2, flexItemCount)];
        } else {
            Arrays.fill(zArr, false);
        }
        if (i18 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        int flexDirection2 = aVar.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i16);
            size = View.MeasureSpec.getSize(i16);
            int largestMainSize = aVar.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = aVar.getPaddingLeft();
            paddingRight = aVar.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i17);
            size = View.MeasureSpec.getSize(i17);
            if (mode2 != 1073741824) {
                size = aVar.getLargestMainSize();
            }
            paddingLeft = aVar.getPaddingTop();
            paddingRight = aVar.getPaddingBottom();
        }
        int i19 = paddingLeft + paddingRight;
        int[] iArr = this.f25883c;
        List flexLinesInternal = aVar.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i26 = iArr != null ? iArr[i18] : 0; i26 < size2; i26++) {
            b bVar = (b) flexLinesInternal.get(i26);
            int i27 = bVar.f25863e;
            if (i27 < size && bVar.f25875q) {
                l(i16, i17, bVar, size, i19, false);
            } else if (i27 > size && bVar.f25876r) {
                q(i16, i17, bVar, size, i19, false);
            }
        }
    }

    public void i(int i16) {
        int[] iArr = this.f25883c;
        if (iArr == null) {
            this.f25883c = new int[Math.max(i16, 10)];
        } else if (iArr.length < i16) {
            this.f25883c = Arrays.copyOf(this.f25883c, Math.max(iArr.length * 2, i16));
        }
    }

    public void j(int i16) {
        long[] jArr = this.f25884d;
        if (jArr == null) {
            this.f25884d = new long[Math.max(i16, 10)];
        } else if (jArr.length < i16) {
            this.f25884d = Arrays.copyOf(this.f25884d, Math.max(jArr.length * 2, i16));
        }
    }

    public void k(int i16) {
        long[] jArr = this.f25885e;
        if (jArr == null) {
            this.f25885e = new long[Math.max(i16, 10)];
        } else if (jArr.length < i16) {
            this.f25885e = Arrays.copyOf(this.f25885e, Math.max(jArr.length * 2, i16));
        }
    }

    public final void l(int i16, int i17, b bVar, int i18, int i19, boolean z16) {
        int i26;
        int i27;
        a aVar;
        a aVar2;
        int iMax;
        double d16;
        a aVar3;
        View view;
        double d17;
        float f16 = bVar.f25868j;
        if (f16 <= 0.0f || i18 < (i26 = bVar.f25863e)) {
            return;
        }
        float f17 = (i18 - i26) / f16;
        bVar.f25863e = i19 + bVar.f25864f;
        if (!z16) {
            bVar.f25865g = Integer.MIN_VALUE;
        }
        int i28 = 0;
        boolean z17 = false;
        int i29 = 0;
        float f18 = 0.0f;
        while (i28 < bVar.f25866h) {
            int i36 = bVar.f25873o + i28;
            a aVar4 = this.f25881a;
            View viewF = aVar4.f(i36);
            if (viewF == null || viewF.getVisibility() == 8) {
                i27 = i26;
            } else {
                FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                int flexDirection = aVar4.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewF.getMeasuredWidth();
                    long[] jArr = this.f25885e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i36];
                    }
                    int measuredHeight = viewF.getMeasuredHeight();
                    long[] jArr2 = this.f25885e;
                    if (jArr2 != null) {
                        long j16 = jArr2[i36];
                        aVar = aVar4;
                        i27 = i26;
                        measuredHeight = (int) (j16 >> 32);
                    } else {
                        aVar = aVar4;
                        i27 = i26;
                    }
                    if (this.f25882b[i36] || flexItem.getFlexGrow() <= 0.0f) {
                        aVar2 = aVar;
                    } else {
                        float flexGrow = measuredWidth + (flexItem.getFlexGrow() * f17);
                        if (i28 == bVar.f25866h - 1) {
                            flexGrow += f18;
                            f18 = 0.0f;
                        }
                        int iRound = Math.round(flexGrow);
                        if (iRound > flexItem.getMaxWidth()) {
                            iRound = flexItem.getMaxWidth();
                            this.f25882b[i36] = true;
                            bVar.f25868j -= flexItem.getFlexGrow();
                            z17 = true;
                        } else {
                            f18 += flexGrow - iRound;
                            double d18 = f18;
                            if (d18 > 1.0d) {
                                iRound++;
                                d16 = d18 - 1.0d;
                            } else if (d18 < -1.0d) {
                                iRound--;
                                d16 = d18 + 1.0d;
                            }
                            f18 = (float) d16;
                        }
                        int iM = m(i17, flexItem, bVar.f25871m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewF.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = viewF.getMeasuredWidth();
                        int measuredHeight2 = viewF.getMeasuredHeight();
                        v(i36, iMakeMeasureSpec, iM, viewF);
                        aVar2 = aVar;
                        aVar2.k(i36, viewF);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i29, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + aVar2.e(viewF));
                    bVar.f25863e += measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight();
                } else {
                    int measuredHeight3 = viewF.getMeasuredHeight();
                    long[] jArr3 = this.f25885e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i36] >> 32);
                    }
                    int measuredWidth3 = viewF.getMeasuredWidth();
                    long[] jArr4 = this.f25885e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i36];
                    }
                    if (this.f25882b[i36] || flexItem.getFlexGrow() <= 0.0f) {
                        aVar3 = aVar4;
                        view = viewF;
                    } else {
                        float flexGrow2 = measuredHeight3 + (flexItem.getFlexGrow() * f17);
                        if (i28 == bVar.f25866h - 1) {
                            flexGrow2 += f18;
                            f18 = 0.0f;
                        }
                        int iRound2 = Math.round(flexGrow2);
                        if (iRound2 > flexItem.getMaxHeight()) {
                            iRound2 = flexItem.getMaxHeight();
                            this.f25882b[i36] = true;
                            bVar.f25868j -= flexItem.getFlexGrow();
                            z17 = true;
                        } else {
                            f18 += flexGrow2 - iRound2;
                            double d19 = f18;
                            if (d19 > 1.0d) {
                                iRound2++;
                                d17 = d19 - 1.0d;
                            } else if (d19 < -1.0d) {
                                iRound2--;
                                d17 = d19 + 1.0d;
                            }
                            f18 = (float) d17;
                        }
                        int iN = n(i16, flexItem, bVar.f25871m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewF.measure(iN, iMakeMeasureSpec2);
                        measuredWidth3 = viewF.getMeasuredWidth();
                        int measuredHeight4 = viewF.getMeasuredHeight();
                        v(i36, iN, iMakeMeasureSpec2, viewF);
                        aVar3 = aVar4;
                        aVar3.k(i36, viewF);
                        view = viewF;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i29, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + aVar3.e(view));
                    bVar.f25863e += measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                    i27 = i26;
                }
                bVar.f25865g = Math.max(bVar.f25865g, iMax);
                i29 = iMax;
            }
            i28++;
            i26 = i27;
        }
        int i37 = i26;
        if (!z17 || i37 == bVar.f25863e) {
            return;
        }
        l(i16, i17, bVar, i18, i19, true);
    }

    public final int m(int i16, FlexItem flexItem, int i17) {
        a aVar = this.f25881a;
        int iD = aVar.d(i16, aVar.getPaddingTop() + aVar.getPaddingBottom() + flexItem.getMarginTop() + flexItem.getMarginBottom() + i17, flexItem.getHeight());
        int size = View.MeasureSpec.getSize(iD);
        return size > flexItem.getMaxHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMaxHeight(), View.MeasureSpec.getMode(iD)) : size < flexItem.getMinHeight() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinHeight(), View.MeasureSpec.getMode(iD)) : iD;
    }

    public final int n(int i16, FlexItem flexItem, int i17) {
        a aVar = this.f25881a;
        int i18 = aVar.i(i16, aVar.getPaddingLeft() + aVar.getPaddingRight() + flexItem.getMarginLeft() + flexItem.getMarginRight() + i17, flexItem.getWidth());
        int size = View.MeasureSpec.getSize(i18);
        return size > flexItem.getMaxWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMaxWidth(), View.MeasureSpec.getMode(i18)) : size < flexItem.getMinWidth() ? View.MeasureSpec.makeMeasureSpec(flexItem.getMinWidth(), View.MeasureSpec.getMode(i18)) : i18;
    }

    public void o(View view, b bVar, int i16, int i17, int i18, int i19) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        a aVar = this.f25881a;
        int alignItems = aVar.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i26 = bVar.f25865g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (aVar.getFlexWrap() == 2) {
                    view.layout(i16, (i17 - i26) + view.getMeasuredHeight() + flexItem.getMarginTop(), i18, (i19 - i26) + view.getMeasuredHeight() + flexItem.getMarginTop());
                    return;
                } else {
                    int i27 = i17 + i26;
                    view.layout(i16, (i27 - view.getMeasuredHeight()) - flexItem.getMarginBottom(), i18, i27 - flexItem.getMarginBottom());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i26 - view.getMeasuredHeight()) + flexItem.getMarginTop()) - flexItem.getMarginBottom()) / 2;
                if (aVar.getFlexWrap() != 2) {
                    int i28 = i17 + measuredHeight;
                    view.layout(i16, i28, i18, view.getMeasuredHeight() + i28);
                    return;
                } else {
                    int i29 = i17 - measuredHeight;
                    view.layout(i16, i29, i18, view.getMeasuredHeight() + i29);
                    return;
                }
            }
            if (alignItems == 3) {
                if (aVar.getFlexWrap() != 2) {
                    int iMax = Math.max(bVar.f25870l - view.getBaseline(), flexItem.getMarginTop());
                    view.layout(i16, i17 + iMax, i18, i19 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((bVar.f25870l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.getMarginBottom());
                    view.layout(i16, i17 - iMax2, i18, i19 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (aVar.getFlexWrap() != 2) {
            view.layout(i16, i17 + flexItem.getMarginTop(), i18, i19 + flexItem.getMarginTop());
        } else {
            view.layout(i16, i17 - flexItem.getMarginBottom(), i18, i19 - flexItem.getMarginBottom());
        }
    }

    public void p(View view, b bVar, boolean z16, int i16, int i17, int i18, int i19) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f25881a.getAlignItems();
        if (flexItem.getAlignSelf() != -1) {
            alignItems = flexItem.getAlignSelf();
        }
        int i26 = bVar.f25865g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z16) {
                    view.layout((i16 - i26) + view.getMeasuredWidth() + flexItem.getMarginLeft(), i17, (i18 - i26) + view.getMeasuredWidth() + flexItem.getMarginLeft(), i19);
                    return;
                } else {
                    view.layout(((i16 + i26) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i17, ((i18 + i26) - view.getMeasuredWidth()) - flexItem.getMarginRight(), i19);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i26 - view.getMeasuredWidth()) + y.c(marginLayoutParams)) - y.b(marginLayoutParams)) / 2;
                if (z16) {
                    view.layout(i16 - measuredWidth, i17, i18 - measuredWidth, i19);
                    return;
                } else {
                    view.layout(i16 + measuredWidth, i17, i18 + measuredWidth, i19);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z16) {
            view.layout(i16 - flexItem.getMarginRight(), i17, i18 - flexItem.getMarginRight(), i19);
        } else {
            view.layout(i16 + flexItem.getMarginLeft(), i17, i18 + flexItem.getMarginLeft(), i19);
        }
    }

    public final void q(int i16, int i17, b bVar, int i18, int i19, boolean z16) {
        View view;
        int iMax;
        a aVar;
        View view2;
        int i26 = bVar.f25863e;
        float f16 = bVar.f25869k;
        if (f16 <= 0.0f || i18 > i26) {
            return;
        }
        float f17 = (i26 - i18) / f16;
        bVar.f25863e = i19 + bVar.f25864f;
        if (!z16) {
            bVar.f25865g = Integer.MIN_VALUE;
        }
        boolean z17 = false;
        int i27 = 0;
        float f18 = 0.0f;
        for (int i28 = 0; i28 < bVar.f25866h; i28++) {
            int i29 = bVar.f25873o + i28;
            a aVar2 = this.f25881a;
            View viewF = aVar2.f(i29);
            if (viewF != null && viewF.getVisibility() != 8) {
                FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                int flexDirection = aVar2.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewF.getMeasuredWidth();
                    long[] jArr = this.f25885e;
                    if (jArr != null) {
                        measuredWidth = (int) jArr[i29];
                    }
                    int measuredHeight = viewF.getMeasuredHeight();
                    long[] jArr2 = this.f25885e;
                    if (jArr2 != null) {
                        long j16 = jArr2[i29];
                        view = viewF;
                        measuredHeight = (int) (j16 >> 32);
                    } else {
                        view = viewF;
                    }
                    if (!this.f25882b[i29] && flexItem.getFlexShrink() > 0.0f) {
                        float flexShrink = measuredWidth - (flexItem.getFlexShrink() * f17);
                        if (i28 == bVar.f25866h - 1) {
                            flexShrink += f18;
                            f18 = 0.0f;
                        }
                        int iRound = Math.round(flexShrink);
                        if (iRound < flexItem.getMinWidth()) {
                            iRound = flexItem.getMinWidth();
                            this.f25882b[i29] = true;
                            bVar.f25869k -= flexItem.getFlexShrink();
                            z17 = true;
                        } else {
                            f18 += flexShrink - iRound;
                            double d16 = f18;
                            if (d16 > 1.0d) {
                                iRound++;
                                f18 -= 1.0f;
                            } else if (d16 < -1.0d) {
                                iRound--;
                                f18 += 1.0f;
                            }
                        }
                        int iM = m(i17, flexItem, bVar.f25871m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        view.measure(iMakeMeasureSpec, iM);
                        int measuredWidth2 = view.getMeasuredWidth();
                        int measuredHeight2 = view.getMeasuredHeight();
                        v(i29, iMakeMeasureSpec, iM, view);
                        aVar2.k(i29, view);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i27, measuredHeight + flexItem.getMarginTop() + flexItem.getMarginBottom() + aVar2.e(view));
                    bVar.f25863e += measuredWidth + flexItem.getMarginLeft() + flexItem.getMarginRight();
                } else {
                    int measuredHeight3 = viewF.getMeasuredHeight();
                    long[] jArr3 = this.f25885e;
                    if (jArr3 != null) {
                        measuredHeight3 = (int) (jArr3[i29] >> 32);
                    }
                    int measuredWidth3 = viewF.getMeasuredWidth();
                    long[] jArr4 = this.f25885e;
                    if (jArr4 != null) {
                        measuredWidth3 = (int) jArr4[i29];
                    }
                    if (this.f25882b[i29] || flexItem.getFlexShrink() <= 0.0f) {
                        aVar = aVar2;
                        view2 = viewF;
                    } else {
                        float flexShrink2 = measuredHeight3 - (flexItem.getFlexShrink() * f17);
                        if (i28 == bVar.f25866h - 1) {
                            flexShrink2 += f18;
                            f18 = 0.0f;
                        }
                        int iRound2 = Math.round(flexShrink2);
                        if (iRound2 < flexItem.getMinHeight()) {
                            iRound2 = flexItem.getMinHeight();
                            this.f25882b[i29] = true;
                            bVar.f25869k -= flexItem.getFlexShrink();
                            z17 = true;
                        } else {
                            f18 += flexShrink2 - iRound2;
                            double d17 = f18;
                            if (d17 > 1.0d) {
                                iRound2++;
                                f18 -= 1.0f;
                            } else if (d17 < -1.0d) {
                                iRound2--;
                                f18 += 1.0f;
                            }
                        }
                        int iN = n(i16, flexItem, bVar.f25871m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewF.measure(iN, iMakeMeasureSpec2);
                        measuredWidth3 = viewF.getMeasuredWidth();
                        int measuredHeight4 = viewF.getMeasuredHeight();
                        v(i29, iN, iMakeMeasureSpec2, viewF);
                        aVar = aVar2;
                        aVar.k(i29, viewF);
                        view2 = viewF;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i27, measuredWidth3 + flexItem.getMarginLeft() + flexItem.getMarginRight() + aVar.e(view2));
                    bVar.f25863e += measuredHeight3 + flexItem.getMarginTop() + flexItem.getMarginBottom();
                }
                bVar.f25865g = Math.max(bVar.f25865g, iMax);
                i27 = iMax;
            }
        }
        if (!z17 || i26 == bVar.f25863e) {
            return;
        }
        q(i16, i17, bVar, i18, i19, true);
    }

    public final int[] r(int i16, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i16];
        Iterator it = list.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            e eVar = (e) it.next();
            int i18 = eVar.f25879d;
            iArr[i17] = i18;
            sparseIntArray.append(i18, eVar.f25880e);
            i17++;
        }
        return iArr;
    }

    public final void s(View view, int i16, int i17) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginLeft = (i16 - flexItem.getMarginLeft()) - flexItem.getMarginRight();
        a aVar = this.f25881a;
        int iMin = Math.min(Math.max(marginLeft - aVar.e(view), flexItem.getMinWidth()), flexItem.getMaxWidth());
        long[] jArr = this.f25885e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) (jArr[i17] >> 32) : view.getMeasuredHeight(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        v(i17, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        aVar.k(i17, view);
    }

    public final void t(View view, int i16, int i17) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int marginTop = (i16 - flexItem.getMarginTop()) - flexItem.getMarginBottom();
        a aVar = this.f25881a;
        int iMin = Math.min(Math.max(marginTop - aVar.e(view), flexItem.getMinHeight()), flexItem.getMaxHeight());
        long[] jArr = this.f25885e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? (int) jArr[i17] : view.getMeasuredWidth(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        v(i17, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        aVar.k(i17, view);
    }

    public void u(int i16) {
        View viewF;
        a aVar = this.f25881a;
        if (i16 >= aVar.getFlexItemCount()) {
            return;
        }
        int flexDirection = aVar.getFlexDirection();
        if (aVar.getAlignItems() != 4) {
            for (b bVar : aVar.getFlexLinesInternal()) {
                Iterator it = ((ArrayList) bVar.f25872n).iterator();
                while (it.hasNext()) {
                    Integer num = (Integer) it.next();
                    View viewF2 = aVar.f(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        t(viewF2, bVar.f25865g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        s(viewF2, bVar.f25865g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f25883c;
        List flexLinesInternal = aVar.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i17 = iArr != null ? iArr[i16] : 0; i17 < size; i17++) {
            b bVar2 = (b) flexLinesInternal.get(i17);
            int i18 = bVar2.f25866h;
            for (int i19 = 0; i19 < i18; i19++) {
                int i26 = bVar2.f25873o + i19;
                if (i19 < aVar.getFlexItemCount() && (viewF = aVar.f(i26)) != null && viewF.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewF.getLayoutParams();
                    if (flexItem.getAlignSelf() == -1 || flexItem.getAlignSelf() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            t(viewF, bVar2.f25865g, i26);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            s(viewF, bVar2.f25865g, i26);
                        }
                    }
                }
            }
        }
    }

    public final void v(int i16, int i17, int i18, View view) {
        long[] jArr = this.f25884d;
        if (jArr != null) {
            jArr[i16] = (i17 & KeyboardMap.kValueMask) | (i18 << 32);
        }
        long[] jArr2 = this.f25885e;
        if (jArr2 != null) {
            jArr2[i16] = (view.getMeasuredWidth() & KeyboardMap.kValueMask) | (view.getMeasuredHeight() << 32);
        }
    }
}
